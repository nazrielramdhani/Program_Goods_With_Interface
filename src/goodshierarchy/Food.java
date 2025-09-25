package goodshierarchy;

class Food extends Goods {
    private int calories;
    
    // Constructor
    public Food(String description, double price, int calories) {
        super(description, price);
        this.calories = calories;
    }
    
    // Getter dan Setter untuk calories (encapsulation)
    public int getCalories() {
        return calories;
    }
    
    public void setCalories(int calories) {
        this.calories = calories;
    }
    
    // Override display method
    @Override
    public void display() {
        super.display();
        System.out.println("Calories: " + calories);
    }
}
