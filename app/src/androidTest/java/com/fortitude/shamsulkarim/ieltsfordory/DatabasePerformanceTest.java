package com.fortitude.shamsulkarim.ieltsfordory;

import android.content.Context;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.fortitude.shamsulkarim.ieltsfordory.database.AdvancedWordDatabase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(AndroidJUnit4.class)
public class DatabasePerformanceTest {

    private AdvancedWordDatabase db;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        db = new AdvancedWordDatabase(context);

        // Populate with some fake data
        db.getWritableDatabase().execSQL("DELETE FROM " + AdvancedWordDatabase.TABLE_NAME);
        db.getWritableDatabase().beginTransaction();
        try {
            for (int i = 0; i < 1000; i++) {
                db.insertData("Word " + i, "False", "False");
            }
            db.getWritableDatabase().setTransactionSuccessful();
        } finally {
            db.getWritableDatabase().endTransaction();
        }
    }

    @After
    public void tearDown() {
        if (db != null) {
            db.getWritableDatabase().execSQL("DELETE FROM " + AdvancedWordDatabase.TABLE_NAME);
            db.close();
        }
    }

    @Test
    public void benchmarkUpdateFavNPlusOne() {
        long startTime = System.currentTimeMillis();

        // Simulate the N+1 problem
        for(int i = 0; i < 1000; i++) {
            db.updateFav("" + (i+1), "False");
        }

        List<Integer> newDataList = new ArrayList<>();
        for(int i = 0; i < 200; i++) {
            newDataList.add(i * 5);
        }

        for(int k = 0; k < newDataList.size(); k++){
            int adva = newDataList.get(k)+1;
            db.updateFav(""+adva,"True");
        }

        long endTime = System.currentTimeMillis();
        System.out.println("N+1 Baseline Time: " + (endTime - startTime) + " ms");
    }
}
