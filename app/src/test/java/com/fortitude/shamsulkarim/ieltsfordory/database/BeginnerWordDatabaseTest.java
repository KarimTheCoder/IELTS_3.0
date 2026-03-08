package com.fortitude.shamsulkarim.ieltsfordory.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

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
public class BeginnerWordDatabaseTest {

    private BeginnerWordDatabase database;

    @Before
    public void setup() {
        Context context = ApplicationProvider.getApplicationContext();
        database = new BeginnerWordDatabase(context);

        // Ensure starting with clean db
        SQLiteDatabase db = database.getWritableDatabase();
        db.delete(BeginnerWordDatabase.TABLE_NAME, null, null);
    }

    @After
    public void teardown() {
        database.close();
    }

    @Test
    public void insertData_shouldInsertDataAndReturnTrue() {
        boolean result = database.insertData("Word1", "1", "1");
        assertTrue("Expected insertData to return true", result);

        Cursor cursor = database.getData();
        assertEquals("Expected 1 row in database", 1, cursor.getCount());

        if (cursor.moveToFirst()) {
            String word = cursor.getString(cursor.getColumnIndexOrThrow(BeginnerWordDatabase.COL2));
            String fav = cursor.getString(cursor.getColumnIndexOrThrow(BeginnerWordDatabase.COL3));
            String learned = cursor.getString(cursor.getColumnIndexOrThrow(BeginnerWordDatabase.COL4));

            assertEquals("Word1", word);
            assertEquals("1", fav);
            assertEquals("1", learned);
        }
        cursor.close();
    }

    @Test
    public void dbUpdate_shouldUpdateWord() {
        database.insertData("Word1", "0", "0");
        Cursor c1 = database.getData();
        c1.moveToFirst();
        String id = c1.getString(c1.getColumnIndexOrThrow(BeginnerWordDatabase.COL1));
        c1.close();

        boolean updateResult = database.dbUpdate(id, "WordUpdated");
        assertTrue("Expected dbUpdate to return true", updateResult);

        Cursor cursor = database.getData();
        cursor.moveToFirst();
        String updatedWord = cursor.getString(cursor.getColumnIndexOrThrow(BeginnerWordDatabase.COL2));
        assertEquals("WordUpdated", updatedWord);
        cursor.close();
    }

    @Test
    public void deleteData_shouldDeleteRowAndReturnCount() {
        database.insertData("Word1", "0", "0");
        database.insertData("Word2", "0", "0");

        Cursor c1 = database.getData();
        c1.moveToFirst();
        String idToDelete = c1.getString(c1.getColumnIndexOrThrow(BeginnerWordDatabase.COL1));
        c1.close();

        int deleteResult = database.deleteData(idToDelete);
        assertEquals("Expected 1 row deleted", 1, deleteResult);

        Cursor cursor = database.getData();
        assertEquals("Expected 1 row remaining", 1, cursor.getCount());
        cursor.close();
    }
}
