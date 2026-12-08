import java.util.Scanner;

// ---------- MAIN CLASS ----------
public class Main {


    static Scanner sc = new Scanner(System.in);// Scanner for user input

    static Patient[] patients = new Patient[100];// Array to store patient records

    static int count = 0;// Total number of patients registered

    // Search Patient by ID
    static int searchPatient(int id) {

        for (int i = 0; i < count; i++) {

            if (patients[i].id == id) {// Check if the patient ID matches
                return i;// Return the index of the patient in the array if found
            }
        }

        return -1;// Return -1 if the patient is not found
    }

    // Method Overloading: Search by Name
    static int searchPatient(String name) {

        for (int i = 0; i < count; i++) {

            if (patients[i].name.equalsIgnoreCase(name)) {// Check if the patient name matches (case-insensitive)
                return i;// Return the index of the patient in the array if found
            }
        }

        return -1;// Return -1 if the patient is not found
    }

    // 1. Register New Patient
    static void addPatient() {

        if (count == 100) {// Check if the patient records are full
            System.out.println("Patient records are full!");
            return;// Exit the method if the records are full
        }

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();// Read the patient ID from user input
        sc.nextLine();// Consume the newline character after reading the integer

        if (id <= 0 || searchPatient(id) != -1) {// Check if the patient ID is valid and not already existing
            System.out.println("Invalid or Existing Patient ID!");
            return;
        }

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {// Check if the patient name is empty or only whitespace
            System.out.println("Invalid Name!");
            return;
        }

        System.out.print("Enter Age: ");// Prompt the user to enter the patient's age
        int age = sc.nextInt();
        sc.nextLine();

        if (age <= 0) {// Check if the age is a positive number
            System.out.println("Invalid Age!");
            return;
        }

        System.out.print("Enter Disease: ");// Prompt the user to enter the disease the patient is suffering from
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name: ");// Prompt the user to enter the name of the doctor assigned to the patient
        String doctor = sc.nextLine();

        patients[count] = new Patient(//create a new Patient object and add it to the patients array
            id, name, age, disease, doctor
        );

        count++;//increment the count of registered patients

        System.out.println("Patient Registered Successfully!");
    }

    // 2. View All Patients
    static void viewPatients() {

        if (count == 0) {
            System.out.println("No Patient Records Found!");
            return;
        }

        System.out.println("\n===== ALL PATIENTS =====");

        for (int i = 0; i < count; i++) {

            // Dynamic Method Dispatch
            Person p = patients[i];//patients[i] is referred to a Patient object, but the object is stored in a variable p
            p.display();
        }
    }

    // 3. Search Patient by ID
    static void searchByID() {//searchByID method is used to search for a patient by their ID earlierly created

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        int index = searchPatient(id);//searchPatient method is called to find the index of the patient with the given ID in the patients array

        if (index == -1) {
            System.out.println("Patient Not Found!");
        } else {
            patients[index].display();
        }
    }

    // 4. Search Patient by Name
    static void searchByName() {//searchByName method is used to search for a patient by their name earlierly created

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        int index = searchPatient(name);

        if (index == -1) {
            System.out.println("Patient Not Found!");
        } else {
            patients[index].display();
        }
    }

    // 5. Update Patient Details
    static void updatePatient() {//updatePatient method is used to update the details of an existing patient in the patients array

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        int index = searchPatient(id);

        if (index == -1) {
            System.out.println("Patient Not Found!");
            return;
        }

        if (!patients[index].admitted) {// Check if the patient is discharged if dischrged, the details cannot be updated
            System.out.println("Cannot Update Discharged Patient!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (name.trim().isEmpty() || age <= 0) {// Check if the new name is empty or the new age is not a positive number
            System.out.println("Invalid Details!");
            return;
        }

        System.out.print("Enter New Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter New Doctor Name: ");
        String doctor = sc.nextLine();

        patients[index].name = name;// Update the patient's name, age, disease, and doctor with the new values provided by the user
        patients[index].age = age;
        patients[index].disease = disease;
        patients[index].doctor = doctor;

        System.out.println("Patient Details Updated Successfully!");
    }

    // 6. Discharge Patient
    static void dischargePatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        int index = searchPatient(id);//search for the patient in the patients array using the searchPatient method

        if (index == -1) {
            System.out.println("Patient Not Found!");
            return;
        }

        if (!patients[index].admitted) {// Check if the patient is already discharged
            System.out.println("Patient Already Discharged!");
            return;
        }

        System.out.print("Enter Number of Days Stayed: ");
        int days = sc.nextInt();

        if (days <= 0) {// Check if the number of days stayed is a positive number
            System.out.println("Invalid Number of Days!");
            return;
        }

        patients[index].days = days;// Update the number of days stayed for the patient
        patients[index].admitted = false;

        System.out.println("Patient Discharged Successfully!");
        System.out.println("Please Generate the Bill.");
    }

    // 7. Generate Patient Bill
    static void generateBill() {
        System.out.print("Enter Patient ID: ");

        int id = sc.nextInt();

        int index = searchPatient(id);//search for the patient in the patients array using the searchPatient method

        if (index == -1) {
            System.out.println("Patient Not Found!");
            return;
        }

        if (patients[index].admitted) {
            System.out.println("Patient Must Be Discharged First!");
            return;
        }

        System.out.println("\n========== HOSPITAL BILL ==========");

        System.out.println("Patient ID   : " + patients[index].id);
        System.out.println("Patient Name : " + patients[index].name);
        System.out.println("Days Stayed  : " + patients[index].days);
        System.out.println("Charge/Day   : Rs.1000");

        System.out.println("-----------------------------------");

        System.out.println("Total Bill   : Rs."
                + patients[index].calculateBill());//calculateBill method is called to calculate the total bill for the patient based on the number of days stayed in the hospital

        System.out.println("===================================");
    }

    // 8. View Admitted Patients
    static void viewAdmittedPatients() {

        boolean found = false;// Flag to check if any admitted patients are found

        System.out.println("\n===== ADMITTED PATIENTS =====");

        for (int i = 0; i < count; i++) {

            if (patients[i].admitted) {
                patients[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Admitted Patients!");
        }
    }

    // 9. Hospital Summary
    static void hospitalSummary() {

        int admitted = 0;
        int discharged = 0;

        for (int i = 0; i < count; i++) {

            if (patients[i].admitted) {
                admitted++;
            } else {
                discharged++;
            }
        }

        System.out.println("\n===== HOSPITAL SUMMARY =====");

        System.out.println("Total Patients      : " + count);
        System.out.println("Admitted Patients   : " + admitted);
        System.out.println("Discharged Patients : " + discharged);

        System.out.println("============================");
    }

    // 10. View Patient Count
    static void viewPatientCount() {

        System.out.println("Total Registered Patients: "
                + Patient.totalPatients);
    }

    // ---------- MAIN METHOD ----------
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("   HOSPITAL PATIENT MANAGEMENT");
            System.out.println("====================================");

            System.out.println("1. Register New Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Search Patient by Name");
            System.out.println("5. Update Patient Details");
            System.out.println("6. Discharge Patient");
            System.out.println("7. Generate Patient Bill");
            System.out.println("8. View Admitted Patients");
            System.out.println("9. Hospital Summary");
            System.out.println("10. View Patient Count");
            System.out.println("0. Exit");

            System.out.println("====================================");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    searchByID();
                    break;

                case 4:
                    searchByName();
                    break;

                case 5:
                    updatePatient();
                    break;

                case 6:
                    dischargePatient();
                    break;

                case 7:
                    generateBill();
                    break;

                case 8:
                    viewAdmittedPatients();
                    break;
                case 9:
                    hospitalSummary();
                    break;

                case 10:
                    viewPatientCount();
                    break;

                case 0:
                    System.out.println("Thank You for Using Hospital Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 0);// Loop until the user chooses to exit

        sc.close();
    }
}

// ---------- INTERFACE ---------- here we just define the method signature, no implementation is provided     
// it is used to calculate the bill for a patient based on the number of days stayed in the hospital
interface Billable {
    double calculateBill();
}

// ---------- ABSTRACT CLASS ----------
abstract class Person {
    int id;
    String name;
    int age;

    Person(int id, String name, int age) {

        this.id = id;
        this.name = name;
        this.age = age;
    }

    abstract void display();
}

// ---------- PATIENT CLASS ----------
class Patient extends Person implements Billable {

    String disease;
    String doctor;
    boolean admitted;
    int days;

    static int totalPatients = 0;

    // Constructor
    Patient(int id, String name, int age,
            String disease, String doctor) {

        super(id, name, age);

        this.disease = disease;
        this.doctor = doctor;
        this.admitted = true;
        this.days = 0;

        totalPatients++;// Increment the total number of patients registered
    }

    // Method Overriding
    @Override
    void display() {

        System.out.println("--------------------------------");
        System.out.println("Patient ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Disease    : " + disease);
        System.out.println("Doctor     : " + doctor);

        if (admitted) {
            System.out.println("Status     : Admitted");
        } else {
            System.out.println("Status     : Discharged");
        }

        System.out.println("--------------------------------");
    }

    // Interface Method Implementation
    @Override
    public double calculateBill() {
        return days * 1000;
    }
}
