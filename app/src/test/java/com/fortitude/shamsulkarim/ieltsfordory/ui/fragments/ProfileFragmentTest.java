package com.fortitude.shamsulkarim.ieltsfordory.ui.fragments;

import org.junit.Test;

import java.util.Locale;

import static org.junit.Assert.*;

public class ProfileFragmentTest {

    @Test
    public void testFormatDate() {
        // We will create a partial mock or subclass to override getCurrentLocale()
        // so we don't depend on Android context
        ProfileFragment fragment = new ProfileFragment() {
            @Override
            public Locale getCurrentLocale() {
                return Locale.US;
            }
        };

        // Normal case (1:30 PM)
        assertEquals("01:30 PM", fragment.formatDate("13:30"));

        // Normal case (8:15 AM)
        assertEquals("08:15 AM", fragment.formatDate("8:15"));

        // Edge case (Midnight)
        assertEquals("12:00 AM", fragment.formatDate("0:0"));

        // Edge case (Noon)
        assertEquals("12:00 PM", fragment.formatDate("12:0"));

        // Exception/Error handling path:
        // By passing an invalid date string that SimpleDateFormat cannot parse,
        // sdf.parse(oldDateString) will throw a ParseException.
        // This triggers the catch (Exception e) block, and the method should
        // gracefully return the default initialized empty string "".
        assertEquals("", fragment.formatDate("invalid-date-string"));

        // Let's also test an empty string
        assertEquals("", fragment.formatDate(""));

        // Let's also test null
        assertEquals("", fragment.formatDate(null));
    }
}
