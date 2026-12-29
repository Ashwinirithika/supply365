(function () {
  'use strict';

  const CONFIG = window.SUPPLY365_CONFIG || {};
  const REGISTER_URL = (CONFIG.apiBaseUrl || '').replace(/\/$/, '') +
    ((CONFIG.endpoints && CONFIG.endpoints.supplierRegister) || '/api/v1/wims/supplier/register-company');

  const COUNTRIES = [
    ['India', 'INR'], ['United States', 'USD'], ['United Kingdom', 'GBP'], ['Germany', 'EUR'],
    ['France', 'EUR'], ['Netherlands', 'EUR'], ['Canada', 'CAD'], ['Australia', 'AUD'],
    ['Singapore', 'SGD'], ['United Arab Emirates', 'AED'], ['Japan', 'JPY'], ['China', 'CNY'],
    ['Brazil', 'BRL'], ['Mexico', 'MXN'], ['South Africa', 'ZAR']
  ];
  const COUNTRY_CURRENCY = Object.fromEntries(COUNTRIES);
  const CURRENCIES = ['INR', 'USD', 'EUR', 'GBP', 'CAD', 'AUD', 'SGD', 'AED', 'JPY', 'CNY', 'BRL', 'MXN', 'ZAR'];

  const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;
  const PHONE_RE = /^\+?[0-9\s\-()]{7,20}$/;

  // Field names match SupplierRegistrationRequest (company + supplier fields + admin user fields).
  const SECTIONS = [
    {
      id: 'company',
      title: 'Company Information',
      fields: [
        { name: 'companyName', label: 'Company name', required: true, maxLength: 150 },
        { name: 'legalName', label: 'Legal name', required: true, maxLength: 200 },
        { name: 'companyEmail', label: 'Company email', type: 'email', required: true, placeholder: 'contact@company.com' },
        { name: 'contactNumber', label: 'Contact number', type: 'tel', required: true, placeholder: '+91 98765 43210' },
        { name: 'country', label: 'Country', type: 'select', required: true, options: COUNTRIES.map(c => c[0]) },
        { name: 'currency', label: 'Currency', type: 'select', required: true, options: CURRENCIES },
        { name: 'website', label: 'Website', type: 'url', placeholder: 'https://www.company.com' },
        { name: 'logoImageLink', label: 'Logo image URL', type: 'url', placeholder: 'https://.../logo.png' },
        { name: 'address', label: 'Address', type: 'textarea', required: true, full: true, maxLength: 500 },
        { name: 'description', label: 'Description', type: 'textarea', full: true, maxLength: 1000,
          help: 'Briefly describe the products or services your company supplies.' }
      ]
    },
    {
      id: 'registration',
      title: 'Tax & Registration',
      fields: [
        { name: 'taxIdentificationNumber', label: 'Tax identification number', required: true, maxLength: 50,
          help: 'e.g. GSTIN, VAT or EIN' },
        { name: 'registrationNumber', label: 'Registration number', required: true, maxLength: 50,
          help: 'Company / business registration number' }
      ]
    },
    {
      id: 'supplier',
      title: 'Supplier Details',
      fields: [
        { name: 'supplierCategory', label: 'Supplier category', type: 'select', required: true,
          options: ['Raw Materials', 'Packaging', 'Electronics', 'Office Supplies',
            'MRO (Maintenance, Repair & Operations)', 'Logistics Services', 'Food & Beverage',
            'Chemicals', 'Textiles', 'Other'] },
        { name: 'supplierType', label: 'Supplier type', type: 'select', required: true,
          options: ['Manufacturer', 'Distributor', 'Wholesaler', 'Service Provider', 'Importer', 'Drop Shipper'] },
        { name: 'leadTimeInDays', label: 'Lead time (days)', type: 'number', min: 0, max: 365, step: 1, integer: true },
        { name: 'minimumOrderValue', label: 'Minimum order value', type: 'number', min: 0, step: '0.01', currencyAddon: true }
      ]
    },
    {
      id: 'contract',
      title: 'Contract & Payment',
      fields: [
        { name: 'paymentTerms', label: 'Payment terms', type: 'select', required: true,
          options: ['Due on Receipt', 'Net 15', 'Net 30', 'Net 45', 'Net 60', 'Net 90', '2/10 Net 30'] },
        { name: 'paymentMethod', label: 'Payment method', type: 'select', required: true,
          options: ['Bank Transfer', 'Wire Transfer', 'ACH', 'UPI', 'Cheque', 'Credit Card', 'Letter of Credit'] },
        { name: 'contractStartDate', label: 'Contract start date', type: 'date' },
        { name: 'contractEndDate', label: 'Contract end date', type: 'date' }
      ]
    },
    {
      id: 'admin',
      title: 'Administrator Account',
      note: 'An administrator user will be created for your company. Login credentials will be emailed to the admin work email.',
      fields: [
        { name: 'adminUserName', label: 'Admin name', required: true, maxLength: 100 },
        { name: 'adminWorkEmail', label: 'Admin work email', type: 'email', required: true, placeholder: 'admin@company.com' },
        { name: 'adminPhoneNumber', label: 'Admin phone number', type: 'tel', required: true }
      ]
    }
  ];

  const FIELDS = SECTIONS.flatMap(s => s.fields);
  const FIELD_BY_NAME = Object.fromEntries(FIELDS.map(f => [f.name, f]));

  const form = document.getElementById('supplierForm');
  const sectionsHost = document.getElementById('formSections');
  const messages = document.getElementById('messages');
  const loading = document.getElementById('loading');
  const attestation = document.getElementById('attestation');
  const attestationMsg = document.getElementById('attestation-msg');
  const attestationMarker = document.getElementById('attestation-marker');
  const successView = document.getElementById('successView');
  const summaryGrid = document.getElementById('summaryGrid');
  const recordName = document.getElementById('recordName');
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

  function buildControl(f) {
    const common = {
      id: f.name,
      name: f.name,
      className: 'form-control',
      'aria-required': f.required ? 'true' : null,
      'aria-describedby': `${f.name}-msg` + (f.help ? ` ${f.name}-help` : '')
    };
    if (f.type === 'select') {
      const sel = el('select', common, [el('option', { value: '', text: '-- None --' })]);
      f.options.forEach(o => sel.appendChild(el('option', { value: o, text: o })));
      return sel;
    }
    if (f.type === 'textarea') {
      return el('textarea', Object.assign(common, { rows: 3, maxlength: f.maxLength, placeholder: f.placeholder }));
    }
    const input = el('input', Object.assign(common, {
      type: f.type || 'text',
      maxlength: f.maxLength,
      placeholder: f.placeholder,
      min: f.min,
      max: f.max,
      step: f.step,
      inputmode: f.type === 'number' ? (f.integer ? 'numeric' : 'decimal') : null,
      autocomplete: f.type === 'email' ? 'email' : f.type === 'tel' ? 'tel' : null
    }));
    if (f.currencyAddon) {
      return el('div', { className: 'input-group' }, [input, el('span', { className: 'input-addon', id: 'currencyAddon', text: '---' })]);
    }
    return input;
  }

  function buildField(f) {
    const label = el('label', { className: 'field-label', for: f.name }, [
      f.required ? el('span', { className: 'required-marker', id: `${f.name}-marker`, 'aria-hidden': 'true', title: 'Mandatory', text: '*' }) : null,
      el('span', { text: f.label })
    ]);
    const control = el('div', { className: 'field-control' }, [
      buildControl(f),
      f.help ? el('div', { className: 'field-help', id: `${f.name}-help`, text: f.help }) : null,
      el('div', { className: 'field-msg', id: `${f.name}-msg`, role: 'alert', hidden: true })
    ]);
    return el('div', { className: 'form-field' + (f.full ? ' full' : '') }, [label, control]);
  }

  function renderForm() {
    SECTIONS.forEach(s => {
      const section = el('section', { className: 'form-section', id: `section-${s.id}`, 'aria-labelledby': `section-${s.id}-title` }, [
        el('h2', { className: 'section-title', id: `section-${s.id}-title`, text: s.title }),
        s.note ? el('div', { className: 'outputmsg outputmsg-info section-note' }, [infoIcon(), el('span', { className: 'msg-text', text: s.note })]) : null,
        el('div', { className: 'section-grid' }, s.fields.map(buildField))
      ]);
      sectionsHost.appendChild(section);
    });
  }

  // ---------- Icons / messages ----------
  function svgIcon(paths) {
    const svg = document.createElementNS('http://www.w3.org/2000/svg', 'svg');
    svg.setAttribute('viewBox', '0 0 24 24');
    svg.setAttribute('aria-hidden', 'true');
    svg.innerHTML = paths;
    return svg;
  }
  const infoIcon = () => svgIcon('<circle cx="12" cy="12" r="9"/><path d="M12 11v5M12 8v.01"/>');
  const errorIcon = () => svgIcon('<circle cx="12" cy="12" r="9"/><path d="M12 7v6M12 16.5v.01"/>');
  const successIcon = () => svgIcon('<circle cx="12" cy="12" r="9"/><path d="M8 12.5l2.5 2.5L16 9.5"/>');

  function showMessage(type, content) {
    const icon = type === 'error' ? errorIcon() : type === 'success' ? successIcon() : infoIcon();
    const text = el('div', { className: 'msg-text' });
    if (typeof content === 'string') text.textContent = content; else text.appendChild(content);
    const close = el('button', { type: 'button', className: 'msg-close', 'aria-label': 'Close message', text: '\u00d7' });
    const msg = el('div', { className: `outputmsg outputmsg-${type}`, role: type === 'error' ? 'alert' : 'status' }, [icon, text, close]);
    close.addEventListener('click', () => msg.remove());
    messages.appendChild(msg);
  }
  const clearMessages = () => { messages.innerHTML = ''; };

  // ---------- Field state ----------
  const getInput = name => document.getElementById(name);
  const valueOf = name => getInput(name).value.trim();

  function updateMandatoryMarker(name) {
    const marker = document.getElementById(`${name}-marker`);
    if (marker) marker.classList.toggle('filled', valueOf(name) !== '');
  }

  function setFieldError(name, message) {
    const input = getInput(name);
    const msg = document.getElementById(`${name}-msg`);
    input.classList.toggle('invalid', !!message);
    input.setAttribute('aria-invalid', message ? 'true' : 'false');
    msg.textContent = message || '';
    msg.hidden = !message;
  }

  function isValidUrl(v) {
    try {
      const u = new URL(v);
      return u.protocol === 'http:' || u.protocol === 'https:';
    } catch (e) {
      return false;
    }
  }

  function validateField(name) {
    const f = FIELD_BY_NAME[name];
    const v = valueOf(name);
    if (!v) return f.required ? `${f.label} is mandatory` : '';
    if (f.type === 'email' && !EMAIL_RE.test(v)) return 'Enter a valid email address';
    if (f.type === 'tel' && !(PHONE_RE.test(v) && v.replace(/\D/g, '').length >= 7)) return 'Enter a valid phone number (7-15 digits)';
    if (f.type === 'url' && !isValidUrl(v)) return 'Enter a valid URL starting with http:// or https://';
    if (f.type === 'number') {
      const n = Number(v);
      if (!Number.isFinite(n)) return 'Enter a valid number';
      if (f.integer && !Number.isInteger(n)) return 'Enter a whole number';
      if (f.min !== undefined && n < f.min) return `Value must be at least ${f.min}`;
      if (f.max !== undefined && n > f.max) return `Value must be at most ${f.max}`;
    }
    if (name === 'contractEndDate') {
      const start = valueOf('contractStartDate');
      if (start && v < start) return 'Contract end date must be on or after the start date';
    }
    return '';
  }

  function validateAll() {
    const missing = [];
    let firstInvalid = null;
    FIELDS.forEach(f => {
      const err = validateField(f.name);
      setFieldError(f.name, err);
      if (err) {
        if (f.required && !valueOf(f.name)) missing.push(f.label);
        firstInvalid = firstInvalid || getInput(f.name);
      }
    });
    const attestOk = attestation.checked;
    attestationMsg.hidden = attestOk;
    attestationMsg.textContent = attestOk ? '' : 'Please confirm the declaration to continue';
    if (!attestOk) firstInvalid = firstInvalid || attestation;
    return { valid: !firstInvalid, missing, firstInvalid };
  }

  // ---------- Payload ----------
  function buildPayload() {
    const payload = {};
    FIELDS.forEach(f => {
      const v = valueOf(f.name);
      if (f.type === 'number') payload[f.name] = v === '' ? null : Number(v);
      else payload[f.name] = v === '' ? null : v;
    });
    return payload;
  }

  async function readError(res) {
    let detail = '';
    try {
      const text = await res.text();
      try {
        const data = JSON.parse(text);
        detail = data.message || data.error || data.detail || '';
        if (data.errors && typeof data.errors === 'object') {
          Object.entries(data.errors).forEach(([field, msg]) => {
            if (FIELD_BY_NAME[field]) setFieldError(field, String(msg));
          });
        }
      } catch (e) {
        detail = text.length < 300 ? text : '';
      }
    } catch (e) { /* ignore body read errors */ }
    return detail || `Registration failed (HTTP ${res.status}). Please try again.`;
  }

  async function submit(e) {
    e.preventDefault();
    if (submitting) return;
    clearMessages();

    const result = validateAll();
    if (!result.valid) {
      if (result.missing.length) {
        showMessage('error', `The following mandatory fields are not filled in: ${result.missing.join(', ')}`);
      } else {
        showMessage('error', 'Please correct the highlighted fields before submitting.');
      }
      result.firstInvalid.focus();
      return;
    }

    const payload = buildPayload();
    setSubmitting(true);
    try {
      const res = await fetch(REGISTER_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json', Accept: 'application/json' },
        body: JSON.stringify(payload)
      });
      if (!res.ok) {
        showMessage('error', await readError(res));
        return;
      }
      let data = {};
      try { data = await res.json(); } catch (err) { /* empty or non-JSON body */ }
      showSuccess(payload, data || {});
    } catch (err) {
      showMessage('error', `Unable to reach the registration service at ${REGISTER_URL}. Please check your connection and try again.`);
    } finally {
      setSubmitting(false);
    }
  }

  function setSubmitting(on) {
    submitting = on;
    loading.hidden = !on;
    document.querySelectorAll('[data-submit], #resetBtn').forEach(b => { b.disabled = on; });
  }

  function setFlowStep(index) {
    document.querySelectorAll('#processFlow li').forEach((li, i) => {
      li.classList.toggle('complete', i < index);
      li.classList.toggle('current', i === index);
      if (i === index) li.setAttribute('aria-current', 'step'); else li.removeAttribute('aria-current');
    });
  }

  function showSuccess(payload, data) {
    const companyId = data.companyId || data.id || data.sysId;
    clearMessages();
    setFlowStep(3);
    const text = document.createDocumentFragment();
    text.append('Supplier company ');
    text.appendChild(el('strong', { text: payload.companyName }));
    text.append(companyId ? ` (${companyId}) has been registered successfully. ` : ' has been registered successfully. ');
    text.append('Login credentials for the administrator have been sent to ');
    text.appendChild(el('strong', { text: payload.adminWorkEmail }));
    text.append('.');
    showMessage('success', text);

    summaryGrid.innerHTML = '';
    const rows = [['Company ID', companyId]].concat(FIELDS.map(f => [f.label, payload[f.name]]));
    rows.forEach(([label, value]) => {
      if (value === null || value === undefined || value === '') return;
      summaryGrid.appendChild(el('div', {}, [el('dt', { text: label }), el('dd', { text: String(value) })]));
    });

    recordName.textContent = payload.companyName;
    form.hidden = true;
    document.querySelector('.form-header-actions').hidden = true;
    successView.hidden = false;
    document.getElementById('content').scrollTop = 0;
  }

  // Runs after the native form reset has restored default values.
  function clearFormState() {
    FIELDS.forEach(f => { setFieldError(f.name, ''); updateMandatoryMarker(f.name); });
    getInput('contractEndDate').removeAttribute('min');
    attestationMsg.hidden = true;
    attestationMarker.classList.remove('filled');
    updateCurrencyAddon();
    clearMessages();
  }

  function resetForm() {
    form.reset();
    clearFormState();
  }

  function updateCurrencyAddon() {
    const addon = document.getElementById('currencyAddon');
    if (addon) addon.textContent = valueOf('currency') || '---';
  }

  // ---------- Events ----------
  function wireEvents() {
    FIELDS.forEach(f => {
      const input = getInput(f.name);
      const onChange = () => {
        updateMandatoryMarker(f.name);
        if (input.classList.contains('invalid')) setFieldError(f.name, validateField(f.name));
      };
      input.addEventListener('input', onChange);
      input.addEventListener('change', onChange);
      input.addEventListener('blur', () => { if (valueOf(f.name)) setFieldError(f.name, validateField(f.name)); });
    });

    getInput('country').addEventListener('change', () => {
      const currency = COUNTRY_CURRENCY[valueOf('country')];
      if (currency && !valueOf('currency')) {
        getInput('currency').value = currency;
        updateMandatoryMarker('currency');
        setFieldError('currency', '');
      }
      updateCurrencyAddon();
    });
    getInput('currency').addEventListener('change', updateCurrencyAddon);
    getInput('contractStartDate').addEventListener('change', () => {
      getInput('contractEndDate').min = valueOf('contractStartDate');
      if (valueOf('contractEndDate')) setFieldError('contractEndDate', validateField('contractEndDate'));
    });

    attestation.addEventListener('change', () => {
      attestationMarker.classList.toggle('filled', attestation.checked);
      if (attestation.checked) attestationMsg.hidden = true;
    });

    form.addEventListener('submit', submit);
    form.addEventListener('reset', () => setTimeout(clearFormState, 0));

    document.getElementById('registerAnotherBtn').addEventListener('click', () => {
      resetForm();
      successView.hidden = true;
      form.hidden = false;
      document.querySelector('.form-header-actions').hidden = false;
      recordName.textContent = 'New record';
      setFlowStep(0);
      getInput('companyName').focus();
    });

    document.getElementById('backBtn').addEventListener('click', () => { window.location.href = 'index.html'; });

    const navigator = document.getElementById('navigator');
    const navToggle = document.getElementById('navToggle');
    if (window.matchMedia('(max-width: 760px)').matches) {
      navigator.classList.add('collapsed');
      navToggle.setAttribute('aria-expanded', 'false');
    }
    navToggle.addEventListener('click', () => {
      const collapsed = navigator.classList.toggle('collapsed');
      navToggle.setAttribute('aria-expanded', String(!collapsed));
    });

    document.getElementById('navFilter').addEventListener('input', e => {
      const q = e.target.value.trim().toLowerCase();
      document.querySelectorAll('#navTree .nav-app').forEach(app => {
        const appMatch = app.querySelector('.nav-app-title').textContent.toLowerCase().includes(q);
        let any = false;
        app.querySelectorAll('li').forEach(li => {
          const match = !q || appMatch || li.textContent.toLowerCase().includes(q);
          li.classList.toggle('nav-hidden', !match);
          any = any || match;
        });
        app.classList.toggle('nav-hidden', !any);
      });
    });
  }

  renderForm();
  wireEvents();
  updateCurrencyAddon();
})();
