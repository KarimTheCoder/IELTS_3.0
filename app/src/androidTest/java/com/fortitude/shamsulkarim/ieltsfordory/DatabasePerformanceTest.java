package com.fortitude.shamsulkarim.ieltsfordory;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.fortitude.shamsulkarim.ieltsfordory.database.BeginnerWordDatabase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;

@RunWith(AndroidJUnit4.class)
public class DatabasePerformanceTest {

    private BeginnerWordDatabase beginnerDatabase;
    private Context context;

    @Before
    public void setUp() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // Use an in-memory database for testing, or clear it if it's file-backed
        beginnerDatabase = new BeginnerWordDatabase(context);
        // Clean up before starting to ensure consistent state
        context.deleteDatabase(BeginnerWordDatabase.DATABASE_NAME);
        beginnerDatabase = new BeginnerWordDatabase(context);
    }

    @After
    public void tearDown() {
        beginnerDatabase.close();
        context.deleteDatabase(BeginnerWordDatabase.DATABASE_NAME);
    }

    @Test
    public void testBaselineInsertion() {
        int recordCount = 1000;
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < recordCount; i++) {
            beginnerDatabase.insertData("" + i, "false", "false");
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("BASELINE_INSERTION_TIME: " + duration + " ms for " + recordCount + " records.");

        assertEquals(recordCount, beginnerDatabase.getProfilesCount());
    }
}