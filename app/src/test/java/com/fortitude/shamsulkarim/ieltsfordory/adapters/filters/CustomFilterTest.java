package com.fortitude.shamsulkarim.ieltsfordory.adapters.filters;

import org.junit.Test;
import static org.junit.Assert.*;

import android.widget.Filter;

import com.fortitude.shamsulkarim.ieltsfordory.adapters.WordRecyclerViewAdapter;

import java.util.ArrayList;

public class CustomFilterTest {

    // Subclass CustomFilter to expose the protected performFiltering method for testing
    private static class TestableCustomFilter extends CustomFilter {
        public TestableCustomFilter(ArrayList<Object> filterList, WordRecyclerViewAdapter adapter) {
            super(filterList, adapter);
        }

        public FilterResults testPerformFiltering(CharSequence constraint) {
            return performFiltering(constraint);
        }
    }

    @Test
    public void performFiltering_withNullList_returnsZeroCountAndNoException() {
        // Arrange
        TestableCustomFilter filter = new TestableCustomFilter(null, null);

        // Act
        Filter.FilterResults resultsWithConstraint = filter.testPerformFiltering("test");
        Filter.FilterResults resultsWithoutConstraint = filter.testPerformFiltering("");

        // Assert
        assertEquals(0, resultsWithConstraint.count);
        assertNotNull(resultsWithConstraint.values);

        assertEquals(0, resultsWithoutConstraint.count);
        assertNotNull(resultsWithoutConstraint.values);
    }

    @Test
    public void performFiltering_withEmptyList_returnsZeroCountAndNoException() {
        // Arrange
        ArrayList<Object> emptyList = new ArrayList<>();
        TestableCustomFilter filter = new TestableCustomFilter(emptyList, null);

        // Act
        Filter.FilterResults resultsWithConstraint = filter.testPerformFiltering("test");
        Filter.FilterResults resultsWithoutConstraint = filter.testPerformFiltering("");

        // Assert
        assertEquals(0, resultsWithConstraint.count);
        assertNotNull(resultsWithConstraint.values);

        assertEquals(0, resultsWithoutConstraint.count);
        assertNotNull(resultsWithoutConstraint.values);
    }
}