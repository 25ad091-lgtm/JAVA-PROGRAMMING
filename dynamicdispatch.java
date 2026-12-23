
class Student {

    // Method 1: Calculate total of 2 subjects
    double calculate(double m1, double m2) {
        return m1 + m2;
    }

    // Method 2: Calculate total of 3 subjects
    double calculate(double m1, double m2, double m3) {
        return m1 + m2 + m3;
    }

    // Method 3: Calculate average of 3 subjects
    double calculate(double total) {
        return total / 3.0;
    }
}

public class dynamicdispatch {

    public static void main(String[] args) {

        Student s1 = new Student();

        double total2 = s1.calculate(70, 60);
        double total3 = s1.calculate(70, 60, 80);
        double average = s1.calculate(total3);

        System.out.println("Total of 2 subjects: " + total2);
        System.out.println("Total of 3 subjects: " + total3);
        System.out.println("Average marks: " + average);
    }
}
