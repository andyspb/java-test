package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.*;

public class BalancedBracketsTest {
  @Test public void recognizesNestedBrackets() { assertTrue(BalancedBrackets.isBalanced("{([])}")); }
  @Test public void rejectsMismatchedAndUnopenedClosingBrackets() {
    assertFalse(BalancedBrackets.isBalanced("{(])}"));
    assertFalse(BalancedBrackets.isBalanced(")"));
  }
}
