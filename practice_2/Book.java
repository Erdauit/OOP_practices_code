package practice_2;

public class Book {
    String title;
    String author;
    int pages;
    
    Book() {
        title = "Unknown";
        author = "Unknown";
        pages = 0;
    }
    
    Book(String t, String a) {
        title = t;
        author = a;
        pages = 100;
    }
    
    Book(String t, String a, int p) {
        title = t;
        author = a;
        pages = p;
    }
    
    public String toString() {
        return title + " by " + author + ", " + pages + " pages";
    }
    
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("1984", "Orwell");
        Book b3 = new Book("Java Programming", "Smith", 500);
        
        System.out.println(b1.toString());
        System.out.println(b2.toString());
        System.out.println(b3.toString());
    }
}
