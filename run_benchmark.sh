#!/bin/bash
# A small script to measure the execution time of the splash screen database insertion

cat << 'JAVAEOF' > app/src/androidTest/java/com/fortitude/shamsulkarim/ieltsfordory/DatabaseInsertionBenchmark.java
package com.fortitude.shamsulkarim.ieltsfordory;

import android.content.Context;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.fortitude.shamsulkarim.ieltsfordory.database.AdvancedWordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.database.BeginnerWordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.database.IntermediatewordDatabase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class DatabaseInsertionBenchmark {

    private Context appContext;
    private AdvancedWordDatabase advanceDb;
    private BeginnerWordDatabase beginnerDb;
    private IntermediatewordDatabase intermediateDb;

    @Before
    public void setUp() {
        appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // Delete existing databases
        appContext.deleteDatabase(AdvancedWordDatabase.DATABASE_NAME);
        appContext.deleteDatabase(BeginnerWordDatabase.DATABASE_NAME);
        appContext.deleteDatabase(IntermediatewordDatabase.DATABASE_NAME);

        advanceDb = new AdvancedWordDatabase(appContext);
        beginnerDb = new BeginnerWordDatabase(appContext);
        intermediateDb = new IntermediatewordDatabase(appContext);
    }

    @After
    public void tearDown() {
        advanceDb.close();
        beginnerDb.close();
        intermediateDb.close();
    }

    @Test
    public void benchmarkInsertion() {
        int itemsToInsert = 1000;

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < itemsToInsert; i++) {
            advanceDb.insertData("" + i, "false", "false");
            beginnerDb.insertData("" + i, "false", "false");
            intermediateDb.insertData("" + i, "false", "false");
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("BENCHMARK_RESULT: Insertion took " + duration + " ms");

        assertTrue("Insertion took too long", duration < 60000); // just to make sure it runs
    }
}
JAVAEOF

# ./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.fortitude.shamsulkarim.ieltsfordory.DatabaseInsertionBenchmark | grep BENCHMARK_RESULT
