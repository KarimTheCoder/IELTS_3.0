package com.fortitude.shamsulkarim.ieltsfordory;

import android.content.Context;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import android.database.sqlite.SQLiteDatabase;

import com.fortitude.shamsulkarim.ieltsfordory.database.BeginnerWordDatabase;

import org.junit.Test;
import org.junit.runner.RunWith;
import android.util.Log;

import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class DatabasePerformanceTest {

    @Test
    public void testDatabaseUpdatePerformance() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        appContext.deleteDatabase(BeginnerWordDatabase.DATABASE_NAME);
        BeginnerWordDatabase db = new BeginnerWordDatabase(appContext);

        // Insert some data
        for (int i = 1; i <= 1000; i++) {
            db.insertData(""+i, "False", "False");
        }

        long startTime = System.currentTimeMillis();
        for (int i = 1; i <= 1000; i++) {
            db.updateFav(""+i, "False");
        }
        long noTransactionTime = System.currentTimeMillis() - startTime;
        Log.d("PerfTest", "Without transaction: " + noTransactionTime + "ms");

        long startTimeTx = System.currentTimeMillis();
        SQLiteDatabase sqliteDb = db.getWritableDatabase();
        sqliteDb.beginTransaction();
        try {
            for (int i = 1; i <= 1000; i++) {
                db.updateFav(""+i, "True");
            }
            sqliteDb.setTransactionSuccessful();
        } finally {
            sqliteDb.endTransaction();
        }
        long transactionTime = System.currentTimeMillis() - startTimeTx;
        Log.d("PerfTest", "With transaction: " + transactionTime + "ms");

        assertTrue("Transaction should be faster", transactionTime < noTransactionTime);
    }
}
