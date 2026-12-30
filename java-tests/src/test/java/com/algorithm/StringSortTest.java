package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class StringSortTest {
  @Test public void sortsCharactersLexicographically() { assertEquals("aabcn", StringSort.sortString("canab")); }
}
