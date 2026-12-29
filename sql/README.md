# Supply365 SQL scripts

SQL scripts for querying the WIMS PostgreSQL database (`wims-db`) and seeding data.

## How to run

**pgAdmin:** open the **Query Tool** on `wims-db`, open a script, select the query you want and press **F5**.

**psql:**

```bash
psql -h localhost -U postgres -d wims-db -f supply365/sql/01_seed_operations.sql
```

Start the WIMS backend at least once before running these scripts. Hibernate (`ddl-auto=update`) creates the tables.

## Scripts

| File | Purpose |
|---|---|
| `01_seed_operations.sql` | Inserts the master list of 54 operations. Safe to re-run. |
| `02_operations_by_company_type.sql` | Fetches the admin operations for `INTERNAL_COMPANY`, `PROCUREMENT_COMPANY` and `SUPPLIER_COMPANY`. |

Run them in number order.

## Schema notes

- Some table names contain hyphens, so they must be double-quoted:
  `SELECT * FROM "supplier-companies";`
- `operations.operation_type` is stored as a number: the position of the value in the `OperationType` enum, starting at 0.

  | Value | Type | Value | Type |
  |---|---|---|---|
  | 0 | SYSTEM | 6 | FINANCE |
  | 1 | PROCUREMENT | 7 | LOGISTICS |
  | 2 | INVENTORY | 8 | INTERNAL_COMPANY |
  | 3 | WAREHOUSE | 9 | EMPLOYEE_MANAGEMENT |
  | 4 | SUPPLIER | 10 | REPORTING |
  | 5 | SALES | 11 | INTEGRATION |

  Adding a new value anywhere except the end of the enum changes these numbers, so add new enum values at the end only.
