
abstract class Food {
    // Instance variable
    String foodname;

    // Constructor
    Food(String foodname) {
        this.foodname = foodname;
    }
    // Abstract method
    abstract void preparefood();
}
// Child class 1
class Pizza extends Food {
    Pizza() {
        super("Pizza");
    }
    @Override
    void preparefood() {
        System.out.println("Preparing food: " + foodname);
        System.out.println("Adding cheese");
        System.out.println(foodname + " ready!");
    }
}
// Child class 2
class Burger extends Food {

    Burger() {
        super("Burger");
    }
    @Override
    void preparefood() {
        System.out.println("Preparing " + foodname);
        System.out.println("Adding veggies");
        System.out.println(foodname + " ready!");
    }
}
// Main class
public class examplefood {
    public static void main(String[] args) {
        Food f = new Pizza();
        Food f2 = new Burger();

        f.preparefood();
        f2.preparefood();
    }
}
