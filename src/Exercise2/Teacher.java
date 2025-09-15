package Exercise2;

import java.util.Scanner;
import java.util.Date;

public class Teacher extends Person {

    private String teacherID;
    private String performanceRating;

    public Teacher() {
        super();
    }

    public Teacher(String fullName, Date Date, String gender, int idNumber,
            String teacherID, String performanceRating) {
        super(fullName, Date, gender, idNumber);
        this.teacherID = teacherID;
        this.performanceRating = performanceRating;
    }

    public String getTeacherID() {
        return teacherID;
    }

    public void setTeacherID(String teacherID) {
        this.teacherID = teacherID;
    }

    public String getPerformanceRating() {
        return performanceRating;
    }

    public void setPerformanceRating(String performanceRating) {
        this.performanceRating = performanceRating;
    }

    @Override
    public void inputInfo() {
        super.inputInfo();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter teacher ID: ");
        teacherID = sc.nextLine();
        evaluatePerformance();
    }

    public void evaluatePerformance() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select performance rating:");
        System.out.println("1. Type A");
        System.out.println("2. Type B");
        System.out.println("3. Type C");
        System.out.print("Your choice: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 ->
                performanceRating = "Type A";
            case 2 ->
                performanceRating = "Type B";
            case 3 ->
                performanceRating = "Type C";
            default ->
                performanceRating = "Unknown";
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Teacher ID: " + teacherID);
        System.out.println("Performance Rating: " + performanceRating);
    }
}
