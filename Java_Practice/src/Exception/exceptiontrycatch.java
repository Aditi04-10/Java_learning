package Exception;

public class exceptiontrycatch {
    static void main() {
        try{
            int result = 10/0;
            System.out.println("TRY STATEMENT");
        } catch (Exception e) {
            System.out.println("EXCEPTION");
        }
        System.out.println("DONE");

        try{
            int[] ar={1,2,3};
            System.out.println(ar[6]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("EXCEPTION IN ARRAY");
        }
        catch(ArithmeticException e){
            System.out.println("ARITHMATIC EXCEPTION");
        }
        finally {
            System.out.println("Hello");
        }
    }
}
