package FunctionalProgramming.FunctionalInterface;

import java.util.function.Function;

public class BiFunction {
    public static java.util.function.BiFunction<Integer, Integer, Integer> addFunction = Integer::sum;

    public static java.util.function.BiFunction<Integer, Integer, Integer> subtractFunction = (a, b) -> a - b;


    static void main() {
        System.out.println(addFunction.apply(10, 20));
        System.out.println(subtractFunction.apply(10, 20));

        Function<Integer, Integer> multiplyBy2 = x -> x*2;

        java.util.function.BiFunction<Integer, Integer, Integer> combinedFunction = addFunction.andThen(multiplyBy2);
        System.out.println(combinedFunction.apply(2,5));
    }
}