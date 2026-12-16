package FunctionalProgramming.FunctionalInterface;

public class BiConsumer {
    static void main() {
        java.util.function.BiConsumer<Integer, Integer> addConsumer = (a,b) -> System.out.println("Addition " + (a+b));
        addConsumer.accept(10,30);
    }
}
