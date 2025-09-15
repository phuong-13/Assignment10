package Exercise2;

import java.util.Scanner;
import java.util.Date;

public class Student extends Person {

    private String studentID;
    private String conduct;

    public Student() {
        super();
    }

    public Student(String fullName, Date birthDate, String gender, int idNumber,
            String studentID, String conduct) {
        super(fullName, birthDate, gender, idNumber);
        this.studentID = studentID;
        this.conduct = conduct;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getConduct() {
        return conduct;
    }

    public void setConduct(String conduct) {
        this.conduct = conduct;
    }

    @Override
    public void inputInfo() {
        super.inputInfo();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        studentID = sc.nextLine();
        evaluateConduct();
    }

    public void evaluateConduct() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select conduct level:");
        System.out.println("1. Excellent");
        System.out.println("2. Good");
        System.out.println("3. Average");
        System.out.println("4. Poor");
        System.out.print("Your choice: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 ->
                conduct = "Excellent";
            case 2 ->
                conduct = "Good";
            case 3 ->
                conduct = "Average";
            case 4 ->
                conduct = "Poor";
            default ->
                conduct = "Unknown";
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student ID: " + studentID);
        System.out.println("Conduct: " + conduct);
    }
}
