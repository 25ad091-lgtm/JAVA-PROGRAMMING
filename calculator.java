
public class calculator {

    // Method 1: Two integer parameters
    int add(int a, int b) {
        return a + b;
    }

    // Method 2: Three integer parameters
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: Two double parameters
    double add(double a, double b) {
        return a + b;
    }

    // Method 4: Integer and double
    double add(int a, double b) {
        return a + b;
    }

    // Method 5: Double and integer
    double add(double b, int a) {
        return b + a;
    }

    public static void main(String[] args) {

        calculator s = new calculator();

        System.out.println(s.add(2, 3));

        System.out.println(s.add(3, 4, 5));

        System.out.println(s.add(2.33, 5.4));

        System.out.println(s.add(4, 6.78));

        System.out.println(s.add(5.78, 3));
    }
}
