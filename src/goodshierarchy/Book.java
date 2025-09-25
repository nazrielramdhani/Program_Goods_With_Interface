package goodshierarchy;

class Book extends Goods implements Taxable {
    private String author;
    
    // Constructor
    public Book(String description, double price, String author) {
        super(description, price);
        this.author = author;
    }
    
    // Getter dan Setter untuk author (encapsulation)
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    // Implementation dari interface Taxable
    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }
    
    // Override display method
    @Override
    public void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Tax: $" + String.format("%.2f", calculateTax()));
        System.out.println("Total Price (with tax): $" + String.format("%.2f", (getPrice() + calculateTax())));
    }
}
