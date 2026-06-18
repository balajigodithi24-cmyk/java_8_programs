package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostVisitedIPAddressFromTheString {

    public static String findTheMostVisitedIpAddress(String input) {

        List<String> ipList = Arrays.stream(input.split(","))
                .map(String::trim)
                .map(s -> s.replace("(", " ").replace(")", " "))
                .map(String::trim)
                .map(s -> s.split(" ")[0])
                .collect(Collectors.toList());

        return ipList.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream().max(Map.Entry.comparingByValue())
                .get().getKey();
    }


    public static void main(String[] args) {
        String input = "(1.0.0.1 nagesh), (1.0.0.2 Ramesh), (1.0.0.2 Suresh)";
        System.out.println(findTheMostVisitedIpAddress(input));

    }
}
