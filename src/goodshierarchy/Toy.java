package goodshierarchy;

class Toy extends Goods implements Taxable {
    private int minimumAge;
    
    // Constructor
    public Toy(String description, double price, int minimumAge) {
        super(description, price);
        this.minimumAge = minimumAge;
    }
    
    // Getter dan Setter untuk minimumAge (encapsulation)
    public int getMinimumAge() {
        return minimumAge;
    }
    
    public void setMinimumAge(int minimumAge) {
        this.minimumAge = minimumAge;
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
        System.out.println("Minimum Age: " + minimumAge);
        System.out.println("Tax: $" + String.format("%.2f", calculateTax()));
        System.out.println("Total Price (with tax): $" + String.format("%.2f", (getPrice() + calculateTax())));
    }
}
