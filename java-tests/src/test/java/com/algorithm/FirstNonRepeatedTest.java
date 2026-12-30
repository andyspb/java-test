package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class FirstNonRepeatedTest {
  @Test public void findsFirstUniqueCharacter() { assertEquals(Character.valueOf('w'), FirstNonRepeated.firstNonRepeatedCharacter("swiss")); }
  @Test public void returnsNullWhenNoCharacterIsUnique() { assertNull(FirstNonRepeated.firstNonRepeatedCharacter("aabb")); }
}
