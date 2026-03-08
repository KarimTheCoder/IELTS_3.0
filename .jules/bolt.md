## 2024-05-24 - N+1 Queries in SQLite Updates
**Learning:** Sequential, un-batched SQLite database updates in loops (e.g. `updateFav(""+(i+1),"False")`) generate severe N+1 transaction overhead because SQLite autocommits and performs a disk fsync for every single statement execution.
**Action:** When updating multiple rows in SQLite databases (e.g., `AdvancedWordDatabase`, `BeginnerWordDatabase`), explicitly wrap the loops in `beginTransaction()`, `setTransactionSuccessful()`, and `endTransaction()` to batch them into a single disk transaction.
