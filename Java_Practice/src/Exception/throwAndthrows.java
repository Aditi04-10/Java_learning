package Exception;
class Libraryy{
    int availableBooks = 3;

    public void borrowBook(int booksRequestedCount) throws Exception{
        if(booksRequestedCount > availableBooks){
            throw new Exception("Not enough books available");
        }
    }
}
public class throwAndthrows {
    static void main() {
        Libraryy l1 = new Libraryy();
        try {
            l1.borrowBook(6);
        }
        catch (Exception e){
            System.out.println("Exception Occured: "+ e.getMessage());
        }
    }

}
