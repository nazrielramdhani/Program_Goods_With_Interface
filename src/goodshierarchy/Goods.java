package goodshierarchy;

public class Goods {
    private String description;
    private double price;
    
    // Constructor
    public Goods(String description, double price) {
        this.description = description;
        this.price = price;
    }
    
    // Getter methods (encapsulation)
    public String getDescription() {
        return description;
    }
    
    public double getPrice() {
        return price;
    }
    
    // Setter methods (encapsulation)
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    // Display method
    public void display() {
        System.out.println("Description: " + description);
        System.out.println("Price: $" + price);
    }    
}
