public class Main {
    public static void main(String[] args) {
        Book pasapatee = new Book("pasapatee","Somchai Saetang",199);
        System.out.println(pasapatee.getDetails());
        pasapatee.updatePrice(1990000);

        Book blank = new Book();
        System.out.println(blank.getDetails());
        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetails());

        // ทดสอบ applyDiscount
        System.out.println("\n--- Test applyDiscount ---");
        Book testBook = new Book("Test Book", "Test Author", 1000.00);
        double[] discounts = {-20, 0, 0.5, 25.00, 50, 100.00, 150};
        for (double d : discounts) {
            System.out.println("\nApplying discount: " + d);
            testBook.applyDiscount(d);
        }
        System.out.println("\n" + testBook.getDetails());
    }
}
