package com.refresh.mind.algorithms.strings;

import java.util.ArrayList;
import java.util.List;

public class ReverseString {
    public static List<String> revers(List<String> sampleInput) {
        List<String> sampleOutput = new ArrayList<>(sampleInput.size());
        for (int i = sampleInput.size() - 1; i >= 0; i--) {
            sampleOutput.add(sampleInput.get(i));
        }
        return sampleOutput;

    }

    public static void reverseStringOfChar(char[] s) {

        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
        System.out.println(s);

    }


    public static String reverseStringOfWord(String input) {
//        StringBuilder result = new StringBuilder(input.length());
////         to char of char
//        char[] charOfArray = input.toCharArray(); // {q ,b ,c}
//        for (int i = charOfArray.length - 1; i >= 0; i--) {
//            result.append(charOfArray[i]);
//        }
//
//
//        return result.toString();
       return new StringBuilder(input).reverse().toString();

    }
}

