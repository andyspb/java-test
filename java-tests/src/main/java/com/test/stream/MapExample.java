package com.test.stream;

import java.util.List;
import java.util.stream.Stream;

public class MapExample {
    public static void main(String... args) {
        System.out.println("StreamTest>>>>");

        List<String> l1 = List.of("1","4","6");
        List<String> l2 = List.of("2", "3","5","7");

        l1.forEach(System.out::print);
        System.out.println("");
        l2.forEach(System.out::print);
        System.out.println("");


        java.util.stream.Stream<String> l3 = Stream.concat(l1.stream(), l2.stream());

        l3.forEach(System.out::print);


    }
}