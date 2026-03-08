package com.fortitude.shamsulkarim.ieltsfordory.ui.fragments;

import org.junit.Test;
import org.junit.runner.RunWith;
import static org.junit.Assert.*;

import android.os.Build;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.util.Locale;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = Build.VERSION_CODES.O_MR1)
public class ProfileFragmentTest {

    @Test
    public void formatDate_validDateString_returnsFormattedString() {
        ProfileFragment fragment = new ProfileFragment() {
            @Override
            public Locale getCurrentLocale() {
                return Locale.US;
            }
        };

        String result = fragment.formatDate("14:30");
        assertEquals("02:30 PM", result);
    }

    @Test
    public void formatDate_invalidDateString_handlesParseExceptionAndReturnsEmpty() {
        ProfileFragment fragment = new ProfileFragment() {
            @Override
            public Locale getCurrentLocale() {
                return Locale.US;
            }
        };

        // Pass a completely unparseable date string to force a ParseException
        String result = fragment.formatDate("invalid-time-string");

        // Due to the exception, newDateString is not assigned the formatted date,
        // and returns the initial value (empty string)
        assertEquals("", result);
    }
}
