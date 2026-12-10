package Exception;
class BooksUnavailableException extends Exception{
    public BooksUnavailableException(String message){
        super(message);
    }
}
class Library2{
    int availableBooks = 3;
    public void borrowBookks(int booksRequestedCount) throws Exception{
        if(booksRequestedCount >availableBooks){
            throw new BooksUnavailableException("Not enough books available");
        }
        if(booksRequestedCount < 0){
            throw new Exception("You must request 1 book");
        }
    }
}

public class CustomException {
    static void main() {
        Library2 l1 = new Library2();
        try{
            l1.borrowBookks(10);
        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println("Exception Occured: "+ e.getMessage());
        }
    }
}
