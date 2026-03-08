package com.fortitude.shamsulkarim.ieltsfordory.adapters.filters;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.util.ArrayList;

import java.lang.reflect.Method;

@RunWith(RobolectricTestRunner.class)
@Config(manifest=Config.NONE)
public class CustomFilterTest {

    @Test
    public void testPerformFilteringWithNullList() throws Exception {
        CustomFilter filter = new CustomFilter(null, null);
        Method method = android.widget.Filter.class.getDeclaredMethod("performFiltering", CharSequence.class);
        method.setAccessible(true);
        Object results = method.invoke(filter, "test");

        java.lang.reflect.Field countField = results.getClass().getField("count");
        java.lang.reflect.Field valuesField = results.getClass().getField("values");

        assertEquals(0, countField.getInt(results));
        assertNotNull(valuesField.get(results));
    }

    @Test
    public void testPerformFilteringWithEmptyList() throws Exception {
        CustomFilter filter = new CustomFilter(new ArrayList<>(), null);
        Method method = android.widget.Filter.class.getDeclaredMethod("performFiltering", CharSequence.class);
        method.setAccessible(true);
        Object results = method.invoke(filter, "test");

        java.lang.reflect.Field countField = results.getClass().getField("count");
        java.lang.reflect.Field valuesField = results.getClass().getField("values");

        assertEquals(0, countField.getInt(results));
        assertNotNull(valuesField.get(results));
    }
}
