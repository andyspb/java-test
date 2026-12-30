package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.*;

public class AnagramTest {
  @Test public void recognizesAnagramsIgnoringSpaces() { assertTrue(Anagram.isAnagram("aabb", "b a b a")); }
  @Test public void rejectsDifferentLetters() { assertFalse(Anagram.isAnagram("abc", "abd")); }
}
