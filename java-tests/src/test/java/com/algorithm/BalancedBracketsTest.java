package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.*;

public class BalancedBracketsTest {
  @Test public void recognizesNestedBrackets() { assertTrue(BalancedBrackets.areParenthesisBalanced("{([])}".toCharArray())); }
  @Test public void rejectsMismatchedAndUnopenedClosingBrackets() {
    assertFalse(BalancedBrackets.areParenthesisBalanced("{(])}".toCharArray()));
    assertFalse(BalancedBrackets.areParenthesisBalanced(")".toCharArray()));
  }
}
