public class Mobile {

    String brand;
    String model;
    double price;

    // Main constructor
    Mobile(String brand, String model, double price) {

        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    //When no data passed
    Mobile() {
        this("Unknown", "Unknown", 0.0);
    }

    Mobile(String brand, String model) {
        this(brand, model, 50000.0); // default price
    }

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("Samsung", "S24");
        Mobile m3 = new Mobile("Apple", "iPhone 16", 150000);

        m1.displayInfo();
        m2.displayInfo();
        m3.displayInfo();
    }
}