(function () {
  'use strict';

  const CONFIG = window.SUPPLY365_CONFIG || {};
  const LOGIN_URL = (CONFIG.apiBaseUrl || '').replace(/\/$/, '') +
    ((CONFIG.endpoints && CONFIG.endpoints.employeeLogin) || '/api/v1/common/login');
  const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;
  const Session = window.Supply365Session;

  // Already signed in: skip the form and go straight to the employee's dashboard.
  const signedIn = Session.load();
  if (Session.dashboardFor(signedIn)) {
    window.location.replace(Session.dashboardFor(signedIn));
    return;
  }
  Session.clear();

  const form = document.getElementById('loginForm');
  const email = document.getElementById('email');
  const password = document.getElementById('password');
  const toggle = document.getElementById('togglePassword');
  const signInBtn = document.getElementById('signInBtn');
  const spinner = signInBtn.querySelector('.spinner');
  const btnLabel = signInBtn.querySelector('.btn-label');
  const messages = document.getElementById('messages');
  let submitting = false;

  // ---------- Rendering ----------
  function el(tag, attrs, children) {
    const node = document.createElement(tag);
    Object.entries(attrs || {}).forEach(([k, v]) => {
      if (v === undefined || v === null || v === false) return;
      if (k === 'className') node.className = v;
      else if (k === 'text') node.textContent = v;
      else node.setAttribute(k, v === true ? '' : v);
    });
    (children || []).forEach(c => c && node.appendChild(c));
    return node;
  }

  function errorIcon() {
    const svg = document.createElementNS('http://www.w3.org/2000/svg', 'svg');
    svg.setAttribute('viewBox', '0 0 24 24');
    svg.setAttribute('aria-hidden', 'true');
    svg.innerHTML = '<circle cx="12" cy="12" r="9"/><path d="M12 7v6M12 16.5v.01"/>';
    return svg;
  }

  function showError(text) {
    clearMessages();
    const close = el('button', { type: 'button', className: 'msg-close', 'aria-label': 'Close message', text: '\u00d7' });
    const msg = el('div', { className: 'outputmsg outputmsg-error', role: 'alert' }, [
      errorIcon(), el('div', { className: 'msg-text', text }), close
    ]);
    close.addEventListener('click', () => msg.remove());
    messages.appendChild(msg);
  }
  const clearMessages = () => { messages.innerHTML = ''; };

  // ---------- Validation ----------
  function setFieldError(input, message) {
    const msg = document.getElementById(`${input.id}-msg`);
    input.classList.toggle('invalid', !!message);
    input.setAttribute('aria-invalid', message ? 'true' : 'false');
    msg.textContent = message;
    msg.hidden = !message;
  }

  function validate() {
    const emailValue = email.value.trim();
    const emailError = !emailValue ? 'Work email is mandatory'
      : !EMAIL_RE.test(emailValue) ? 'Enter a valid email address' : '';
    const passwordError = password.value ? '' : 'Password is mandatory';
    setFieldError(email, emailError);
    setFieldError(password, passwordError);
    if (emailError) email.focus();
    else if (passwordError) password.focus();
    return !emailError && !passwordError;
  }

  // ---------- Sign in ----------
  // The backend reads the "auth" header as Base64("email:password") decoded with UTF-8.
  function encodeCredentials(user, pass) {
    const bytes = new TextEncoder().encode(`${user}:${pass}`);
    let binary = '';
    bytes.forEach(b => { binary += String.fromCharCode(b); });
    return btoa(binary);
  }

  async function readError(res) {
    let detail = '';
    try {
      const data = await res.json();
      detail = data.message || data.error || '';
    } catch (e) { /* empty or non-JSON body */ }
    if (res.status === 403) return detail || 'Invalid email or password.';
    return detail || `Sign in failed (HTTP ${res.status}). Please try again.`;
  }

  function setSubmitting(on) {
    submitting = on;
    signInBtn.disabled = on;
    spinner.hidden = !on;
    btnLabel.textContent = on ? 'Signing in\u2026' : 'Sign in';
    email.readOnly = on;
    password.readOnly = on;
  }

  async function submit(e) {
    e.preventDefault();
    if (submitting) return;
    clearMessages();
    if (!validate()) return;

    setSubmitting(true);
    let res;
    try {
      res = await fetch(LOGIN_URL, {
        method: 'POST',
        headers: { Accept: 'application/json', auth: encodeCredentials(email.value.trim(), password.value) }
      });
    } catch (err) {
      showError(`Unable to reach the sign-in service at ${LOGIN_URL}. Please check your connection and try again.`);
      setSubmitting(false);
      return;
    }

    if (!res.ok) {
      showError(await readError(res));
      setSubmitting(false);
      if (res.status === 403) {
        password.value = '';
        password.focus();
      }
      return;
    }

    let employee = null;
    try { employee = await res.json(); } catch (err) { /* handled below */ }
    const dashboard = Session.dashboardFor(employee);
    if (!dashboard) {
      showError(employee
        ? 'Your account is not linked to a supplier, procurement or internal company. Please contact your administrator.'
        : 'Unexpected response from the sign-in service. Please try again.');
      setSubmitting(false);
      return;
    }

    Session.save(employee);
    window.location.replace(dashboard);
  }

  // ---------- Events ----------
  form.addEventListener('submit', submit);

  [email, password].forEach(input => input.addEventListener('input', () => {
    if (input.classList.contains('invalid')) setFieldError(input, '');
  }));

  toggle.addEventListener('click', () => {
    const show = password.type === 'password';
    password.type = show ? 'text' : 'password';
    toggle.textContent = show ? 'Hide' : 'Show';
    toggle.setAttribute('aria-label', show ? 'Hide password' : 'Show password');
    toggle.setAttribute('aria-pressed', String(show));
    password.focus();
  });

  document.getElementById('year').textContent = new Date().getFullYear();
  email.focus();
})();
