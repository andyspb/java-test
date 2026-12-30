package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class MaxDigitSumTest {
  @Test public void computesMaximumPairSumForMatchingDigitSums() {
    assertEquals(93, MaxDigitSum.maxSum(new int[] {51, 71, 17, 42}));
  }
  @Test public void returnsMinusOneWhenNoDigitSumsMatch() {
    assertEquals(-1, MaxDigitSum.maxSum(new int[] {51, 32, 43}));
  }
}
