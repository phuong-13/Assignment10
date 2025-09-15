package Exercise2;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Scanner;

public class Person {

    protected String fullName;
    protected Date Date;
    protected String gender;
    protected int idNumber;

    public Person() {
    }

    public Person(String fullName, Date birthDate, String gender, int idNumber) {
        this.fullName = fullName;
        this.Date = birthDate;
        this.gender = gender;
        this.idNumber = idNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getBirthDate() {
        return Date;
    }

    public void setBirthDate(Date birthDate) {
        this.Date = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    public void inputInfo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full name: ");
        fullName = sc.nextLine();

        System.out.print("Enter birth date (dd/MM/yyyy): ");
        String dateStr = sc.nextLine();
        try {
            Date = new SimpleDateFormat("dd/MM/yyyy").parse(dateStr);
        } catch (ParseException e) {
            Date = new Date();
        }

        System.out.print("Enter gender: ");
        gender = sc.nextLine();

        System.out.print("Enter ID number: ");
        idNumber = Integer.parseInt(sc.nextLine());
    }

    public void displayInfo() {
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Full name: " + fullName);
        System.out.println("Birth date: " + df.format(Date));
        System.out.println("Gender: " + gender);
        System.out.println("ID number: " + idNumber);
    }

}
