package FunctionalProgramming.FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streams1 {
    static void main() {
        List<String> items = Arrays.asList("Apple", "Banana", "Cherry");
        for(String fruit : items) System.out.println(fruit);

        //using Streams
        Stream<String> Stream = items.stream();
        Stream.forEach(System.out::println);
        Stream<String> StreamNew = items.stream();
        Stream<String> filteredStream = StreamNew.filter(name -> name.startsWith("B"));
        filteredStream.forEach(System.out::println);

        //More concise code
        items.stream().filter(name -> name.startsWith("B")).forEach(System.out::println);
    }
}
