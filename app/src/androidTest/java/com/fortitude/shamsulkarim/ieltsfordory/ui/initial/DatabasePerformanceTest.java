package com.fortitude.shamsulkarim.ieltsfordory.ui.initial;

import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.fortitude.shamsulkarim.ieltsfordory.database.BeginnerWordDatabase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import android.util.Log;

import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class DatabasePerformanceTest {

    private BeginnerWordDatabase beginnerDatabase;
    private Context context;
    private static final String TAG = "PerfTest";

    @Before
    public void setUp() {
        context = ApplicationProvider.getApplicationContext();
        beginnerDatabase = new BeginnerWordDatabase(context);
        // Insert some dummy data
        for (int i = 1; i <= 1000; i++) {
            beginnerDatabase.insertData("" + i, "False", "False");
        }
    }

    @After
    public void tearDown() {
        context.deleteDatabase(BeginnerWordDatabase.DATABASE_NAME);
    }

    @Test
    public void testUpdateFavPerformance() {
        int beginnerSize = 1000;

        long startTime = System.currentTimeMillis();

        for(int i = 0; i < beginnerSize; i++){
            beginnerDatabase.updateFav(""+(i+1),"False");
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        Log.d(TAG, "Duration for N+1 updates: " + duration + " ms");
        System.out.println("Duration for N+1 updates: " + duration + " ms");
    }
}
