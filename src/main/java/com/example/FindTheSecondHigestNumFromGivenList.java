package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindTheSecondHigestNumFromGivenList {

    static List<Integer> list = Arrays.asList(50,60,8,10,30,90,4,36);



    public static void main(String[] args) {
        Integer secondNumber = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondNumber);
    }
}
