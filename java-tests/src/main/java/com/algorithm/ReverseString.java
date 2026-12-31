package com.algorithm;

public class ReverseString {

  public static String reverse(String value) {
    return new StringBuilder(value).reverse().toString();
  }

  public static void main(String[] args) {
    System.out.println("ReverseString >>>");

    String string = "Hello, World!";
    String rev = reverse(string);
    System.out.println(string + '\n' + rev);
  }
}
