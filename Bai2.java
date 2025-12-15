package btvn;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String fullName = "";
        String email = "";
        String phoneNumber = "";
        String password = "";

        int choice;

        do {
            System.out.println("\n************** USER MANAGEMENT **************");
            System.out.println("1. Enter user information");
            System.out.println("2. Normalize full name");
            System.out.println("3. Validate email");
            System.out.println("4. Validate phone number");
            System.out.println("5. Validate password");
            System.out.println("6. Exit");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter full name: ");
                    fullName = scanner.nextLine();

                    System.out.print("Enter email: ");
                    email = scanner.nextLine();

                    System.out.print("Enter phone number: ");
                    phoneNumber = scanner.nextLine();

                    System.out.print("Enter password: ");
                    password = scanner.nextLine();
                    break;

                case 2:
                    if (fullName.isEmpty()) {
                        System.out.println("Full name is empty!");
                    } else {
                        fullName = fullName.trim().toLowerCase();
                        String[] words = fullName.split("\\s+");
                        String normalizedName = "";

                        for (String word : words) {
                            normalizedName +=
                                    Character.toUpperCase(word.charAt(0)) +
                                            word.substring(1) + " ";
                        }

                        fullName = normalizedName.trim();
                        System.out.println("Normalized full name: " + fullName);
                    }
                    break;

                case 3:
                    String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
                    if (Pattern.matches(emailRegex, email)) {
                        System.out.println("Valid email!");
                    } else {
                        System.out.println("Invalid email!");
                    }
                    break;

                case 4:
                    String phoneRegex = "^0\\d{9}$";
                    if (Pattern.matches(phoneRegex, phoneNumber)) {
                        System.out.println("Valid phone number!");
                    } else {
                        System.out.println("Invalid phone number!");
                    }
                    break;

                case 5:
                    String passwordRegex =
                            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$";

                    if (Pattern.matches(passwordRegex, password)) {
                        System.out.println("Valid password!");
                    } else {
                        System.out.println("Invalid password!");
                    }
                    break;

                case 6:
                    System.out.println("Exit program!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        scanner.close();
    }
}
