
class Milk {
    void display() {
        System.out.println("Cow gives milk!");
    }
}

class Curd extends Milk {
    void healthy() {
        System.out.println("Healthy curd is derived from milk");
    }
}

class Paneer extends Milk {
    void protein() {
        System.out.println("Protein paneer is derived from milk");
    }
}

public class hierarchical {
    public static void main(String[] args) {

        Curd c = new Curd();
        Paneer p = new Paneer();

        c.display();
        c.healthy();

        p.display();
        p.protein();
    }
}
