package com.refresh.mind.java21features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class ImprativeVsDeclartive {
//
//    static void main(String[] args) {
//
//        sumListOfNumbers();
//        removeDuplicateFromListOfIntegers();
//
//
//    }

    public static List<Integer> removeDuplicateFromListOfIntegers(List<Integer> initialList) {
        // Imperative
        List<Integer> nonDuplicate = new ArrayList<>();
        for (Integer integer : initialList) {
            if (!nonDuplicate.contains(integer)) {
                nonDuplicate.add(integer);
            }
        }
//        Declarative
        List<Integer> nonDuplicate2 = initialList.stream().toList().stream().distinct().toList();


        return nonDuplicate;

    }

    public static void sumListOfNumbers() {
        /**
         * Sum number from 1 to 100
         * */

        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            sum += i;
        }
        System.out.printf("sum = %d", sum);


        /**
         * Declarative
         * */
        int summ = IntStream.rangeClosed(0, 100).parallel().sum();
        System.out.printf("summ = %d", summ);
    }
}
