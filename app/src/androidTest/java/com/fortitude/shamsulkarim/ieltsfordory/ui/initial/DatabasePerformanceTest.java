package com.fortitude.shamsulkarim.ieltsfordory.ui.initial;

import android.content.Context;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.junit.Test;
import org.junit.runner.RunWith;
import android.util.Log;
import com.fortitude.shamsulkarim.ieltsfordory.database.BeginnerWordDatabase;

@RunWith(AndroidJUnit4.class)
public class DatabasePerformanceTest {

    @Test
    public void testInsertPerformance() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.deleteDatabase(BeginnerWordDatabase.DATABASE_NAME);
        BeginnerWordDatabase db = new BeginnerWordDatabase(context);

        long startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            db.insertData("" + i, "false", "false");
        }
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        Log.i("PerformanceTest", "Time taken for 1000 inserts: " + duration + " ms");
    }
}
