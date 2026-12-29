// Runtime configuration for the Supply365 WIM frontend.
// When served over http (dev-server.ps1), API calls go to the same origin and are proxied to the backend.
window.SUPPLY365_CONFIG = {
  apiBaseUrl: location.protocol.startsWith('http') ? '' : 'http://localhost:8085',
  endpoints: {
    supplierRegister: '/api/v1/wims/supplier/register-company',
    employeeLogin: '/api/v1/common/login'
  }
};
