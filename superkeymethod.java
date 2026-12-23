
class Parent {

    void display() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child class method");
    }

    void show() {
        display();        // Calls Child class method
        super.display(); // Calls Parent class method
    }
}

public class superkeymethod {

    public static void main(String[] args) {

        Child c = new Child();

        c.show();
    }
}
