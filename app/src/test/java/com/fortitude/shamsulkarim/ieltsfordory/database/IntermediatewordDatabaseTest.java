package com.fortitude.shamsulkarim.ieltsfordory.database;

import android.content.Context;
import android.database.Cursor;

import androidx.test.core.app.ApplicationProvider;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
public class IntermediatewordDatabaseTest {

    private IntermediatewordDatabase database;

    @Before
    public void setup() {
        Context context = ApplicationProvider.getApplicationContext();
        database = new IntermediatewordDatabase(context);
    }

    @After
    public void tearDown() {
        if (database != null) {
            database.close();
        }
    }

    @Test
    public void insertData_successfulInsert_returnsTrue() {
        // Arrange
        String word = "aberration";
        String fav = "false";
        String learned = "true";

        // Act
        boolean result = database.insertData(word, fav, learned);

        // Assert
        assertTrue("Expected insertData to return true", result);

        // Verify data was actually inserted
        Cursor cursor = database.getData();
        assertEquals("Expected 1 row in the database", 1, cursor.getCount());

        cursor.moveToFirst();
        assertEquals(word, cursor.getString(cursor.getColumnIndex(IntermediatewordDatabase.COL2)));
        assertEquals(fav, cursor.getString(cursor.getColumnIndex(IntermediatewordDatabase.COL3)));
        assertEquals(learned, cursor.getString(cursor.getColumnIndex(IntermediatewordDatabase.COL4)));

        cursor.close();
    }

    @Test
    public void insertData_multipleInserts_successful() {
        // Act
        boolean result1 = database.insertData("word1", "false", "false");
        boolean result2 = database.insertData("word2", "true", "false");

        // Assert
        assertTrue(result1);
        assertTrue(result2);

        Cursor cursor = database.getData();
        assertEquals("Expected 2 rows in the database", 2, cursor.getCount());
        cursor.close();
    }

    @Test
    public void insertData_nullValues_successful() {
        // Act
        boolean result = database.insertData(null, null, null);

        // Assert
        assertTrue(result);

        Cursor cursor = database.getData();
        assertEquals("Expected 1 row in the database", 1, cursor.getCount());
        cursor.close();
    }
}
