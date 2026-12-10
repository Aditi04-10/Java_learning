package Exception;

class Library{
    int availableBooks = 3;

    public void borrowBooks(int book){
        try{
            int[] borrow = {101, 102, 103};
            System.out.println(borrow[book]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Book doesn't exist");
        }
        catch(NullPointerException e){ //We can use multiple catch
            System.out.println("NULL");
        }
        finally {
            System.out.println("THANKYOU");
        }
    }
}
public class LibraryBorrowBooks {
    static void main() {
        Library L1 = new Library();
        L1.borrowBooks(6);

    }
}
