import sqlite3
import time
import os

if os.path.exists("test1.db"): os.remove("test1.db")
if os.path.exists("test2.db"): os.remove("test2.db")

# No explicit transaction (Python sqlite3 auto-commits per statement if isolation_level=None)
t1 = time.time()
conn1 = sqlite3.connect("test1.db", isolation_level=None)
conn1.execute("CREATE TABLE test (ID INTEGER PRIMARY KEY, WORD TEXT)")
for i in range(1000):
    conn1.execute("INSERT INTO test (WORD) VALUES (?)", (str(i),))
conn1.close()
t2 = time.time()
print(f"No Transaction (1000 inserts): {(t2-t1)*1000:.2f}ms")

# With transaction
t3 = time.time()
conn2 = sqlite3.connect("test2.db") # Default is isolation_level="" which uses transactions
conn2.execute("CREATE TABLE test (ID INTEGER PRIMARY KEY, WORD TEXT)")
conn2.execute("BEGIN TRANSACTION")
for i in range(1000):
    conn2.execute("INSERT INTO test (WORD) VALUES (?)", (str(i),))
conn2.commit()
conn2.close()
t4 = time.time()
print(f"With Transaction (1000 inserts): {(t4-t3)*1000:.2f}ms")
