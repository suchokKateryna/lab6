package ucu.edu.ua.com;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class Main2 {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Coconnut");
        
        Set<Integer> newFr = fruits.stream()
            .filter(s -> s.length() > 5)
            .map(s -> s.length())
            .collect(Collectors.toSet());
        System.out.println(newFr);

        List<List<String>> list = List.of(
            List.of("1", "2", "3"),
            List.of("4", "5", "6")
        );

        List<String> newList1 = list.stream()
            .flatMap(List::stream)
            .toList();

        System.out.println(newList1);
    
    }



}