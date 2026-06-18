package com.example;

import java.sql.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrintTheSmallestMissingNumber {

    public static int findTheSmallestMissingNumber(int[] arr) {

        Set<Integer> set =Arrays.stream(arr)
                .filter(n -> n>0)
                .boxed()
                //.map(n -> (Integer)n)
                .collect(Collectors.toSet());


        return IntStream.iterate(1, i ->i+1)
                .filter(n -> !set.contains(n))
                .findFirst().getAsInt();
    }
    public static void main(String[] args) {
        int[] arr = {4,8,-1,0,5,-3,3,1};
        System.out.println(findTheSmallestMissingNumber(arr));
    }

}
