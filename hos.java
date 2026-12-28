import java.util.Scanner;

// Hospital class
class hospital {

    int patient_id, patient_age;
    String patient_name, doctor_name;

    // Constructor
    hospital(int patient_id, int patient_age,
             String patient_name, String doctor_name) {

        this.patient_id = patient_id;
        this.patient_age = patient_age;
        this.patient_name = patient_name;
        this.doctor_name = doctor_name;
    }

    void details() {
        System.out.println("---- Hospital Management System ----");
    }
}

// Display menu
class displaydetails {

    void display() {
        System.out.println("1. Add Patient");
        System.out.println("2. View Patient");
        System.out.println("3. Search Patient");
        System.out.println("4. Doctor Details");
        System.out.println("5. Appointment");
        System.out.println("6. Billing");
        System.out.println("7. Exit");
    }
}

// Add patient
class addpatient {

    void add(String patient_name, int patient_id, int patient_age) {

        System.out.println("Patient name: " + patient_name);
        System.out.println("Patient id: " + patient_id);
        System.out.println("Patient age: " + patient_age);
        System.out.println("Patient added successfully");
    }
}

// View patient
class viewpatient {

    void view(int patient_id, String patient_name, int patient_age) {

        System.out.println("Patient id: " + patient_id);
        System.out.println("Patient name: " + patient_name);
        System.out.println("Patient age: " + patient_age);
    }
}

// Search patient
class searchpatient {

    void search(int patient_id, String patient_name) {

        System.out.println("Patient found!");
        System.out.println("Patient id: " + patient_id);
        System.out.println("Patient name: " + patient_name);
    }
}

// Doctor details
class doctordetails {

    void doctor(String doctor_name, String specialization) {

        System.out.println("Doctor name: " + doctor_name);
        System.out.println("Specialization: " + specialization);
    }
}

// Appointment
class appointment {

    void book(String patient_name, String doctor_name,String appointment_date) {

        System.out.println("Patient name: " + patient_name);
        System.out.println("Doctor name: " + doctor_name);
        System.out.println("Appointment date: " + appointment_date);
        System.out.println("Appointment booked successfully");
    }
}

// Billing
class billing {

    void bill(String patient_name, int patient_id, double amount) {

        System.out.println("Patient name: " + patient_name);
        System.out.println("Patient id: " + patient_id);
        System.out.println("Total bill: " + amount);
    }
}

// Main class
public class hos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object creation
        hospital h = new hospital(0, 0, "", "");
        displaydetails d = new displaydetails();
        addpatient a = new addpatient();
        viewpatient v = new viewpatient();
        searchpatient s = new searchpatient();
        doctordetails doc = new doctordetails();
        appointment ap = new appointment();
        billing b = new billing();

        h.details();
        d.display();

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {

            case 1: {
                System.out.println("Enter patient name:");
                String name = sc.nextLine();

                System.out.println("Enter patient id:");
                int id = sc.nextInt();

                System.out.println("Enter patient age:");
                int age = sc.nextInt();

                a.add(name, id, age);
                break;
            }

            case 2: {
                System.out.println("Enter patient id:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter patient name:");
                String name = sc.nextLine();

                System.out.println("Enter patient age:");
                int age = sc.nextInt();

                v.view(id, name, age);
                break;
            }

            case 3: {
                System.out.println("Enter patient id:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter patient name:");
                String name = sc.nextLine();

                s.search(id, name);
                break;
            }

            case 4: {
                System.out.println("Enter doctor name:");
                String doctor = sc.nextLine();

                System.out.println("Enter specialization:");
                String specialization = sc.nextLine();

                doc.doctor(doctor, specialization);
                break;
            }

            case 5: {
                System.out.println("Enter patient name:");
                String patient = sc.nextLine();

                System.out.println("Enter doctor name:");
                String doctor = sc.nextLine();

                System.out.println("Enter appointment date:");
                String date = sc.nextLine();

                ap.book(patient, doctor, date);
                break;
            }

            case 6: {
                System.out.println("Enter patient name:");
                String name = sc.nextLine();

                System.out.println("Enter patient id:");
                int id = sc.nextInt();

                System.out.println("Enter bill amount:");
                double amount = sc.nextDouble();

                b.bill(name, id, amount);
                break;
            }

            case 7: {
                System.out.println("Thank you!");
                break;
            }

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
