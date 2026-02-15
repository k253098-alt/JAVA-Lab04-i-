public class LibraryBook {

    String title;
    double price;

    // If no data
    LibraryBook() {
        this.title = "Unknown";
        this.price = 0;
    }

    // if title is provided
    LibraryBook(String title) {
        this.title = title;
        this.price = 500;
    }

    // if title and price both are provided
    LibraryBook(String title, double price) {
        this.title = title;
        this.price = price;
    }

    // display
    void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {


        LibraryBook b1 = new LibraryBook();
        LibraryBook b2 = new LibraryBook("Java Programming");
        LibraryBook b3 = new LibraryBook("Data Structures", 750);

        b1.displayInfo();
        b2.displayInfo();
        b3.displayInfo();
    }
}