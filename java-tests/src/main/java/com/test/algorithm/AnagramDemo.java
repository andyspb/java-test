package com.test.algorithm;

public class AnagramDemo {
  public static void main(String[] args) {
    AlgorithmDemoAssertions.check(Anagram.isAnagram("aabb", "b a b a"), "anagrams with spaces");
    AlgorithmDemoAssertions.check(!Anagram.isAnagram("abc", "abd"), "different letters are not anagrams");
    System.out.println("Anagram demo passed");
  }
}
