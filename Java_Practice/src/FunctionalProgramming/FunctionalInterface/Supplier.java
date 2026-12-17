package FunctionalProgramming.FunctionalInterface;

public class Supplier {
    static void main() {
        java.util.function.Supplier<Double> randomNum = Math::random;
        System.out.println(randomNum.get());
    }
}
