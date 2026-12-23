package com.test.algorithm;

public class FirstNonRepeatedDemo {
  public static void main(String[] args) {
    AlgorithmDemoAssertions.check(FirstNonRepeated.firstNonRepeatedCharacter("swiss") == 'w', "first unique character");
    AlgorithmDemoAssertions.check(FirstNonRepeated.firstNonRepeatedCharacter("aabb") == null, "no unique character");
    System.out.println("FirstNonRepeated demo passed");
  }
}
