# Supply365 WIM – Frontend

ServiceNow-style UI for Warehouse & Inventory Management. Plain HTML/CSS/JS – no build step.

## Pages

| Page | Description |
|---|---|
| `index.html` | Supplier Portal homepage (ServiceNow Service Portal style): hero search and service tiles. The **Register Supplier Company** tile opens the registration form; **Sign in** opens the login page. |
| `register.html` | Supplier Company registration form (ServiceNow platform UI style) with an onboarding process-flow bar: Register Company → Admin Account Created → Credentials Emailed → Sign In. |
| `login.html` | Employee sign-in for all platforms (supplier, procurement and internal employees). |
| `supplier-dashboard.html` | Dashboard for supplier company employees. |
| `procurement-dashboard.html` | Dashboard for procurement company employees. |
| `internal-dashboard.html` | Dashboard for internal company employees. |

## Use case: Supplier registration

`register.html` renders the **Supplier Company – New record** form. On submit it calls:

```
POST http://localhost:8085/api/v1/wims/supplier/register-company
Content-Type: application/json
```

### Request body (`SupplierCompanyRegistrationRequest`)

| Field | Type | Required |
|---|---|---|
| companyName, legalName, companyEmail, contactNumber, country, currency, address | string | yes |
| website, logoImageLink, description | string | no |
| taxIdentificationNumber, registrationNumber | string | yes |
| supplierCategory, supplierType, paymentTerms, paymentMethod | string | yes |
| contractStartDate, contractEndDate | string (`yyyy-MM-dd`) | no |
| leadTimeInDays | integer | no |
| minimumOrderValue | number | no |
| adminUserName, adminWorkEmail, adminPhoneNumber | string | yes |

Empty optional fields are sent as `null`. Server-managed fields (`companyId`, `status`, `onboardingStatus`, `rating`, audit fields) are not sent.

### Expected responses

- **2xx** – optional JSON such as `{ "companyId": "COMP-001" }`; the ID is shown in the success message.
- **4xx/5xx** – JSON `{ "message": "...", "errors": { "<fieldName>": "..." } }`. `message` is shown at the top of the form, and each entry in `errors` is shown under its field.

## Use case: Employee login

`login.html` signs in employees of every platform with their work email and password. It calls:

```
POST http://localhost:8085/api/v1/common/login
auth: <Base64 of "workEmail:password">
```

- **200** – the employee JSON. The frontend picks the dashboard from the company the employee belongs to:

  | Employee field set | Dashboard |
  |---|---|
  | `supplierCompany` | `supplier-dashboard.html` |
  | `procurementCompany` | `procurement-dashboard.html` |
  | `internalCompany` | `internal-dashboard.html` |

  An employee with no company link stays on the login page with an error.
- **403** – `{ "message": "Invalid email or password provided." }`, shown above the form.

The signed-in employee is kept in `sessionStorage` (without the password) until **Sign out** or the tab is closed. Each dashboard sends signed-out visitors to `login.html` and employees of another platform to their own dashboard. The backend has no session or token yet, so these checks only control navigation; they do not protect data.

Dashboards show the employee's profile, company, roles and permissions. Navigator modules appear only when one of the employee's roles grants the matching `VIEW_*` permission; the modules themselves are not built yet.

The login path is set in `js/config.js` (`endpoints.employeeLogin`).

## Run

```powershell
pwsh -File supply365\frontend\dev-server.ps1      # http://localhost:5500
```

The dev server serves the UI and proxies `/api/*` to `http://localhost:8085` (override with `-Port` / `-Backend`), so no CORS config is needed on the backend. It forwards the `auth` header used by login.

Alternatively:

- Open `index.html` directly in a browser (calls `http://localhost:8085` directly, so the backend must allow CORS, including the `auth` header for login), **or**
- Copy the folder into the Spring Boot app's `src/main/resources/static/` so it is served from the same origin.

The API base URL is configured in `js/config.js`.
