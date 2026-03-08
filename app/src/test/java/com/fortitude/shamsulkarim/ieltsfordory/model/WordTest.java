package com.fortitude.shamsulkarim.ieltsfordory.model;

import org.junit.Test;

import static org.junit.Assert.*;

public class WordTest {

    @Test
    public void testFullConstructor() {
        String expectedWord = "Abundant";
        String expectedTranslation = "Present in great quantity";
        String expectedExtra = "More than adequate";
        String expectedPronun = "uh-bun-duhnt";
        String expectedGrammar = "adjective";
        String expectedExample1 = "The river has an abundant supply of fish.";
        String expectedExample2 = "We had abundant evidence to prove his guilt.";
        String expectedExample3 = "Food was abundant.";
        int expectedDatabasePosition = 42;
        String expectedLevel = "Advanced";

        Word word = new Word(
                expectedWord,
                expectedTranslation,
                expectedExtra,
                expectedPronun,
                expectedGrammar,
                expectedExample1,
                expectedExample2,
                expectedExample3,
                expectedDatabasePosition,
                expectedLevel
        );

        assertEquals(expectedWord, word.word);
        assertEquals(expectedTranslation, word.translation);
        assertEquals(expectedExtra, word.extra);
        assertEquals(expectedPronun, word.pronun);
        assertEquals(expectedGrammar, word.grammar);
        assertEquals(expectedExample1, word.example1);
        assertEquals(expectedExample2, word.example2);
        assertEquals(expectedExample3, word.example3);
        assertEquals(expectedDatabasePosition, word.databasePosition);
        assertEquals(expectedLevel, word.level);
    }
}
