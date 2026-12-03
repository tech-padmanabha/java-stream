package com.basics;

import java.util.*;
import java.util.stream.Stream;

public class StreamCreation {
    public static void main(String[] args) {
        // 1-step stream creation Initialization of direct stream
        Stream<String> simpleStream= Stream.of("A", "B","C", "D");
        // 2-step using array with Arrays.stream
        String[] strArr = {"F", "B","C", "H"};
        Stream<String> streamArray = Arrays.stream(strArr);

        // 3-step using List of data
        List<String> colorList = Arrays.asList("Red", "Blue", "Green","Blue");
        Stream<String> streamList = colorList.stream();


        //4-step using set of data
        Set<String> colorSet = new HashSet<>(colorList);
        Stream<String> streamSet = colorSet.stream();

        //-step using Map of data
        Map<Integer, String> colorMap = Map.of(
                1,"Red",
                2,"Blue",
                3, "Green"
        );

        // to do complete entry
        Stream<Map.Entry<Integer, String>> streamMap = colorMap.entrySet().stream();
        // to do only with keys
        Stream<Integer> streamKeys = colorMap.keySet().stream();
        // to do only with values
        Stream<String> streamValues = colorMap.values().stream();


        streamValues.forEach(System.out::println);

    }
}
