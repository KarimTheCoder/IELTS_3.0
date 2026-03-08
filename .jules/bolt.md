## 2024-05-24 - N+1 Query in SQLite Data Loading
**Learning:** SQLite inserts by default open a new transaction for every single row if not explicitly wrapped in one. In a tight loop (e.g. iterating a string array of words), this leads to excessive disk I/O and severe performance bottleneck.
**Action:** Always wrap batch inserts with `db.beginTransaction()`, `db.setTransactionSuccessful()`, and `db.endTransaction()` using a `try-finally` block to drastically reduce disk writes.
