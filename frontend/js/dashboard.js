(function () {
  'use strict';

  const Session = window.Supply365Session;
  const platform = document.body.dataset.platform;
  const employee = Session.load();

  // Signed-out users go to sign in; employees of another platform go to their own dashboard.
  const ownDashboard = Session.dashboardFor(employee);
  if (!ownDashboard) {
    Session.clear();
    window.location.replace('login.html');
    return;
  }
  if (Session.platformOf(employee) !== platform) {
    window.location.replace(ownDashboard);
    return;
  }

  // Navigator modules are shown only when one of the employee's roles grants the listed permission.
  const ADMINISTRATION = {
    title: 'Administration',
    modules: [
      ['Employees', 'VIEW_EMPLOYEE'], ['Roles', 'VIEW_ROLE'], ['Operations', 'VIEW_OPERATION'],
      ['Company Profile', 'VIEW_COMPANY_PROFILE'], ['Reports', 'VIEW_REPORTS'], ['Activity Log', 'VIEW_ACTIVITY_LOG']
    ]
  };
  const PROCUREMENT = { title: 'Procurement', modules: [['Purchase Requests', 'VIEW_PURCHASE_REQUEST'], ['Purchase Orders', 'VIEW_PURCHASE_ORDER']] };
  const SUPPLIERS = { title: 'Supplier Management', modules: [['Suppliers', 'VIEW_SUPPLIER']] };
  const WAREHOUSE = {
    title: 'Warehouse & Inventory',
    modules: [['Warehouses', 'VIEW_WAREHOUSE'], ['Products', 'VIEW_PRODUCT'], ['Inventory', 'VIEW_INVENTORY'], ['Goods Receipts', 'VIEW_GOODS_RECEIPT']]
  };
  const FINANCE = { title: 'Finance', modules: [['Invoices', 'VIEW_INVOICE']] };

  const COMPANY_FIELDS = [['companyId', 'Company ID'], ['legalName', 'Legal name'], ['status', 'Status']];

  const PLATFORMS = {
    supplier: {
      companyKey: 'supplierCompany',
      companyFields: COMPANY_FIELDS.concat([
        ['onboardingStatus', 'Onboarding status'], ['supplierCategory', 'Supplier category'],
        ['supplierType', 'Supplier type'], ['paymentTerms', 'Payment terms'], ['country', 'Country'], ['currency', 'Currency']
      ]),
      apps: [
        { title: 'Orders & Fulfilment', modules: [['Purchase Orders', 'VIEW_PURCHASE_ORDER'], ['Goods Receipts', 'VIEW_GOODS_RECEIPT']] },
        { title: 'Catalog', modules: [['Products', 'VIEW_PRODUCT']] },
        FINANCE
      ]
    },
    procurement: {
      companyKey: 'procurementCompany',
      companyFields: COMPANY_FIELDS.concat([
        ['procurementCode', 'Procurement code'], ['procurementType', 'Procurement type'],
        ['defaultPaymentTerms', 'Default payment terms'], ['defaultCurrency', 'Default currency'], ['country', 'Country']
      ]),
      apps: [PROCUREMENT, SUPPLIERS, WAREHOUSE, FINANCE]
    },
    internal: {
      companyKey: 'internalCompany',
      companyFields: COMPANY_FIELDS.concat([['ownerName', 'Owner'], ['country', 'Country'], ['currency', 'Currency']]),
      apps: [SUPPLIERS, WAREHOUSE, PROCUREMENT, FINANCE]
    }
  };

  const config = PLATFORMS[platform];
  const company = employee[config.companyKey] || {};
  const displayName = employee.userName || employee.workEmail || 'Employee';

  // ---------- Helpers ----------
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

  const isBlank = v => v === null || v === undefined || v === '';
  const humanize = v => String(v).toLowerCase().replace(/_/g, ' ').replace(/^\w/, c => c.toUpperCase());

  function formatDate(value) {
    const m = /^(\d{4})-(\d{2})-(\d{2})/.exec(String(value));
    if (!m) return String(value);
    return new Date(+m[1], +m[2] - 1, +m[3]).toLocaleDateString(undefined, { day: 'numeric', month: 'short', year: 'numeric' });
  }

  function initials(name) {
    const local = String(name).split('@')[0];
    const words = local.split(/[\s._-]+/).filter(Boolean);
    const letters = words.length > 1 ? words[0][0] + words[1][0] : local.slice(0, 2);
    return letters.toUpperCase();
  }

  function fillDetails(list, rows) {
    rows.forEach(([label, value]) => {
      if (isBlank(value)) return;
      list.appendChild(el('dt', { text: label }));
      list.appendChild(el('dd', { text: String(value) }));
    });
    if (!list.children.length) list.appendChild(el('dd', { className: 'empty-note', text: 'No details available.' }));
  }

  // De-duplicated across roles, keyed by operation name.
  function collectPermissions() {
    const byName = new Map();
    (employee.roles || []).forEach(role => (role.permissions || []).forEach(op => {
      if (op && op.operationName) byName.set(op.operationName, op);
    }));
    return Array.from(byName.values());
  }

  // ---------- Rendering ----------
  const permissions = collectPermissions();
  const granted = new Set(permissions.map(op => op.operationName));

  function renderBanner() {
    document.getElementById('userAvatar').textContent = initials(displayName);
    document.getElementById('userName').textContent = displayName;
    document.getElementById('userChip').title = employee.workEmail || displayName;
  }

  function renderNavigator() {
    const tree = document.getElementById('navTree');
    const home = el('li', { className: 'nav-app' }, [
      el('span', { className: 'nav-app-title', text: 'Home' }),
      el('ul', {}, [el('li', {}, [el('a', { className: 'nav-module active', href: ownDashboard, 'aria-current': 'page', text: 'Dashboard' })])])
    ]);
    tree.appendChild(home);

    config.apps.concat([ADMINISTRATION]).forEach(app => {
      const items = app.modules
        .filter(([, permission]) => granted.has(permission))
        .map(([label]) => el('li', {}, [el('span', { className: 'nav-module disabled', title: 'Coming soon', text: label })]));
      if (!items.length) return;
      tree.appendChild(el('li', { className: 'nav-app' }, [
        el('span', { className: 'nav-app-title', text: app.title }),
        el('ul', {}, items)
      ]));
    });
  }

  function renderSummary() {
    document.getElementById('companyHeading').textContent = company.companyName || '';
    document.getElementById('welcome').textContent = `Welcome, ${displayName}`;
    document.getElementById('welcomeSub').textContent = [employee.designation, company.companyName].filter(Boolean).join(' \u00b7 ');

    fillDetails(document.getElementById('profileDetails'), [
      ['Employee ID', employee.employeeId],
      ['Name', employee.userName],
      ['Designation', employee.designation],
      ['Work email', employee.workEmail],
      ['Phone', employee.phoneNumber],
      ['Joining date', isBlank(employee.joiningDate) ? null : formatDate(employee.joiningDate)],
      ['Organisation', employee.organisation],
      ['Base location', employee.baseLocation]
    ]);

    fillDetails(document.getElementById('companyDetails'), [['Company name', company.companyName]].concat(
      config.companyFields.map(([key, label]) => {
        const value = company[key];
        return [label, /status$/i.test(key) && !isBlank(value) ? humanize(value) : value];
      })
    ));

    const roles = (employee.roles || []).map(r => r.roleName).filter(Boolean);
    fillDetails(document.getElementById('accessDetails'), [
      ['Roles', roles.length ? roles.join(', ') : 'No roles assigned'],
      ['Permissions', String(permissions.length)]
    ]);
  }

  function renderPermissions() {
    const host = document.getElementById('permissions');
    if (!permissions.length) {
      host.appendChild(el('p', { className: 'empty-note', text: 'No permissions are assigned to your roles yet.' }));
      return;
    }
    const groups = new Map();
    permissions.forEach(op => {
      const type = op.operationType || 'OTHER';
      if (!groups.has(type)) groups.set(type, []);
      groups.get(type).push(op.operationName);
    });
    Array.from(groups.keys()).sort().forEach(type => {
      const chips = groups.get(type).sort().map(name => el('li', { className: 'chip', title: name, text: humanize(name) }));
      host.appendChild(el('div', { className: 'permission-group' }, [
        el('h3', { text: humanize(type) }),
        el('ul', { className: 'chips' }, chips)
      ]));
    });
  }

  // ---------- Events ----------
  function wireEvents() {
    document.getElementById('signOutBtn').addEventListener('click', () => {
      Session.clear();
      window.location.replace('login.html');
    });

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
  }

  renderBanner();
  renderNavigator();
  renderSummary();
  renderPermissions();
  wireEvents();
  document.body.hidden = false;
})();
