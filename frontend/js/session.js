// Browser-side store for the signed-in employee, shared by the login page and the dashboards.
// The backend has no session or token yet, so this only drives navigation; it is not a security boundary.
(function () {
  'use strict';

  const STORAGE_KEY = 'supply365.employee';

  const DASHBOARDS = {
    supplier: 'supplier-dashboard.html',
    procurement: 'procurement-dashboard.html',
    internal: 'internal-dashboard.html'
  };

  // An employee belongs to exactly one company; that company decides the platform and dashboard.
  function platformOf(employee) {
    if (!employee) return null;
    if (employee.supplierCompany) return 'supplier';
    if (employee.procurementCompany) return 'procurement';
    if (employee.internalCompany) return 'internal';
    return null;
  }

  function dashboardFor(employee) {
    return DASHBOARDS[platformOf(employee)] || null;
  }

  function save(employee) {
    // The login response currently includes the password; never keep it in the browser.
    const { password, ...safeEmployee } = employee;
    sessionStorage.setItem(STORAGE_KEY, JSON.stringify(safeEmployee));
    return safeEmployee;
  }

  function load() {
    try {
      return JSON.parse(sessionStorage.getItem(STORAGE_KEY));
    } catch (e) {
      return null;
    }
  }

  function clear() {
    sessionStorage.removeItem(STORAGE_KEY);
  }

  window.Supply365Session = { DASHBOARDS, platformOf, dashboardFor, save, load, clear };
})();
