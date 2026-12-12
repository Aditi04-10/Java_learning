package FunctionalProgramming.FunctionalInterface;

interface BookActions{
    void perform(); //Have exactly one abstract method
}
public class Lamda {
    static void main() {

        //STEP 1
        BookActions action = new BookActions() {
            @Override
            public void perform() {
                System.out.println("Action performed");
            }
        };
        action.perform();

        //STEP 2
        BookActions action2 = () ->{
            System.out.println("Action performed");
        };
        action2.perform();

        //STEP 3
        BookActions action3 = () -> System.out.println("Action performed");
        action3.perform();

    }

}