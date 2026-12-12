package FunctionalProgramming.FunctionalInterface;

interface operation{
    int add(int a, int b);
}
public class LamdaPractice {
    static void main() {
        operation op = (int a, int b) -> {
            return a + b;
        };
        System.out.println(op.add(10, 20));
    }



}


