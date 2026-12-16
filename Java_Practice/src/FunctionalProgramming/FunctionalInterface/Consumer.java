package FunctionalProgramming.FunctionalInterface;

import java.util.Arrays;
import java.util.List;

public class Consumer {
    static void main() {

        //java.util.function.Consumer<String> Consumer1 =(str) -> System.out.println(str);
        java.util.function.Consumer<String> consumer1 = System.out::println;
        java.util.function.Consumer<String> consumer2 = str -> System.out.println("Length :" + str.length());

        consumer1.accept("Hello");
        consumer1.accept("Hi");
        consumer2.accept("Hello");
        consumer2.accept("Hi");

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        java.util.function.Consumer<Integer> MultiplyByTwo = n -> System.out.println(n*2);
        numbers.forEach(MultiplyByTwo);
    }
}
