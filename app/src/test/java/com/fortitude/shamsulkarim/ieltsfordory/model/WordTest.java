package com.fortitude.shamsulkarim.ieltsfordory.model;

import org.junit.Test;
import static org.junit.Assert.*;

public class WordTest {

    @Test
    public void testConstructor_10Params() {
        Word word = new Word("word1", "trans1", "extra1", "pronun1", "grammar1", "ex1", "ex2", "ex3", 10, "level1");

        assertEquals("word1", word.word);
        assertEquals("trans1", word.translation);
        assertEquals("extra1", word.extra);
        assertEquals("pronun1", word.pronun);
        assertEquals("grammar1", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("ex2", word.example2);
        assertEquals("ex3", word.example3);
        assertEquals(10, word.databasePosition);
        assertEquals("level1", word.level);
    }

    @Test
    public void testConstructor_7Params() {
        Word word = new Word("word2", "trans2", "pronun2", "grammar2", "ex1", "ex2", "ex3");

        assertEquals("word2", word.word);
        assertEquals("trans2", word.translation);
        assertEquals("pronun2", word.pronun);
        assertEquals("grammar2", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("ex2", word.example2);
        assertEquals("ex3", word.example3);
        assertEquals("", word.level);
    }

    @Test
    public void testConstructor_9Params() {
        Word word = new Word("word3", "trans3", "extra3", "pronun3", "grammar3", "ex1", "ex2", "ex3", "nothing");

        assertEquals("word3", word.word);
        assertEquals("trans3", word.translation);
        assertEquals("extra3", word.extra);
        assertEquals("pronun3", word.pronun);
        assertEquals("grammar3", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("ex2", word.example2);
        assertEquals("ex3", word.example3);
        assertEquals("", word.level);
    }

    @Test
    public void testConstructor_9Params_favNum_number() {
        Word word = new Word("word4", "trans4", "extra4", "pronun4", "grammar4", "ex1", "level4", 42, 100);

        assertEquals("word4", word.word);
        assertEquals("trans4", word.translation);
        assertEquals("extra4", word.extra);
        assertEquals("pronun4", word.pronun);
        assertEquals("grammar4", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("level4", word.level);
        assertEquals(42, word.favNum);
        assertEquals(100, word.number);
    }

    @Test
    public void testConstructor_11Params_favNum_number() {
        Word word = new Word("word5", "trans5", "extra5", "pronun5", "grammar5", "ex1", "ex2", "ex3", "level5", 55, 200);

        assertEquals("word5", word.word);
        assertEquals("trans5", word.translation);
        assertEquals("extra5", word.extra);
        assertEquals("pronun5", word.pronun);
        assertEquals("grammar5", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("ex2", word.example2);
        assertEquals("ex3", word.example3);
        assertEquals("level5", word.level);
        assertEquals(55, word.favNum);
        assertEquals(200, word.number);
    }

    @Test
    public void testConstructor_6Params() {
        Word word = new Word("word6", "trans6", "pronun6", "grammar6", "ex1", "level6");

        assertEquals("word6", word.word);
        assertEquals("trans6", word.translation);
        assertEquals("pronun6", word.pronun);
        assertEquals("grammar6", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("level6", word.level);
    }

    @Test
    public void testConstructor_8Params() {
        Word word = new Word("word7", "trans7", "pronun7", "grammar7", "ex1", "ex2", "ex3", "level7");

        assertEquals("word7", word.word);
        assertEquals("trans7", word.translation);
        assertEquals("pronun7", word.pronun);
        assertEquals("grammar7", word.grammar);
        assertEquals("ex1", word.example1);
        assertEquals("ex2", word.example2);
        assertEquals("ex3", word.example3);
        assertEquals("level7", word.level);
    }
}
