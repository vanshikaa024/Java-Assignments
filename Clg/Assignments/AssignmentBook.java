class Book {
    int bookId;
    String title;
    String author;
    double price;
    static String libraryName;
    static int bookCount;

    Book(){
        bookId = 101;
        title = "Java Programming";
        author = "James Gosling";
        price = 650.0;
    }
    void displayBook(){
        
    }

    static void displayLibraryName(){
        System.out.println(libraryName);
    }
    static void displayBookCount(){
        
    }

}

public class AssignmentBook{

    public static void main(String[] args) {
        Book.libraryName = "City Central Library";
        Book b1 = new Book();
        Book b2 = new Book();
        Book b3 = new Book();
        

    }
}


