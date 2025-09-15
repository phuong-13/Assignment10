package Exercise2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PersonList list = new PersonList();
        int choice;

        do {
            System.out.println("1. Enter information (Student / Teacher)");
            System.out.println("2. Display all people");
            System.out.print("Your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Choose type:");
                    System.out.println("1. Student");
                    System.out.println("2. Teacher");
                    System.out.print("Your choice: ");
                    int type = Integer.parseInt(sc.nextLine());

                    if (type == 1) {
                        list.addPerson(new Student());
                    } else if (type == 2) {
                        list.addPerson(new Teacher());
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }
                case 2 ->
                    list.displayAll();
                default ->
                    System.out.println("Invalid option!");
            }

            System.out.print("Continue? (1-yes, 0-no): ");
            choice = Integer.parseInt(sc.nextLine());
        } while (choice == 1);

        System.out.println("Program ended.");
    }
}
