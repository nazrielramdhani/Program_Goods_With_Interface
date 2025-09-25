package goodshierarchy;

public class GoodsDemo {
    public static void main(String[] args) {
        // Testing Food
        System.out.println("=== FOOD ITEM ===");
        Food food = new Food("Organic Apple", 2.50, 95);
        food.display();
        
        System.out.println("\n=== TOY ITEM ===");
        Toy toy = new Toy("LEGO Building Set", 45.99, 6);
        toy.display();
        
        System.out.println("\n=== BOOK ITEM ===");
        Book book = new Book("Java Programming Guide", 29.99, "John Smith");
        book.display();
        
        // Testing encapsulation dengan setter
        System.out.println("\n=== TESTING ENCAPSULATION ===");
        book.setPrice(34.99);
        book.setAuthor("Jane Doe");
        System.out.println("Updated book price: $" + book.getPrice());
        System.out.println("Updated book author: " + book.getAuthor());
        System.out.println("New tax amount: $" + String.format("%.2f", book.calculateTax()));
    }
}
