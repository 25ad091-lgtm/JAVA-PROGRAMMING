public class student {

    String name;
    int rollno;
    float marks;

    void studentdetails() {
        System.out.println("----Student Details----");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        student s1 = new student();

        s1.name = "mashu";
        s1.rollno = 24;
        s1.marks = 87.9f;

        s1.studentdetails();
    }
}

    

