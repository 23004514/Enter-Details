import java.io.FileWriter;
import java.util.ArrayList;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.HashMap;

public class Project {

    static ArrayList<HashMap<String, String>> students = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Entering application
        System.out.println("STUDENT MANAGEMENT APPLICATION");

        for (int i = 1; i <= 30; i++) {
            System.out.print("*");
        }

        System.out.println();

        System.out.println("Enter (1) to launch menu or any other key to exit:");
        String Choice = input.nextLine();

        if (!Choice.equals("1")) {
            System.out.println("Exiting application.");
        } else {
            showMenu();
        }
    }

    public static void showMenu() {
        int choice = 0;
        do {
            // Main menu
            System.out.println("===== MENU =====");
            System.out.println("1. Capture a new student");
            System.out.println("2. Search for a student");
            System.out.println("3. Delete a student");
            System.out.println("4. Print student report");
            System.out.println("5. Exit Application");

            try {
                choice = input.nextInt();
                input.nextLine(); //The number entered
                Dispalyitems(choice);
                
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number from 1 to 5.");
                input.nextLine(); // Try again
            }
        } while (choice != 5);
    }

    public static void Dispalyitems(int choice) {
        switch (choice) {
            case 1 -> addStudent();
            case 2 -> {
                System.out.print("Enter the student ID or name to search: ");
                String search = input.nextLine();
                searchStudent(search);
            }
            case 3 -> {
                System.out.print("Enter the student ID or name to delete: ");
                String delete = input.nextLine();
                deleteStudent(delete);
            }
            case 4 -> printStudentReport();
            case 5 -> System.out.println("THANK YOU!!");
            default -> System.out.println("Invalid number.");
        }
    }

    public static void addStudent() {
        System.out.println("Enter details of a new student");

        for (int i = 1; i <= 30; i++) {
            System.out.print("*");
        }
        System.out.println();

        String answer;
        do {
            System.out.print("Enter the student ID: ");
            String ID = input.nextLine();

            System.out.print("Enter the student name: ");
            String name = input.nextLine();

            int age = 0;
            boolean validAge = false;
            while (!validAge) {
                try {
                    System.out.print("Enter the student age: ");
                    age = input.nextInt();
                    input.nextLine();
                    if (age >= 16) {
                        validAge = true;
                    } else {
                        System.out.println("Age must be 16 or greater. Try again.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a valid number for age.");
                    input.nextLine(); // Enter a number not a letter
                }
            }

            System.out.print("Enter the student Email: ");
            String Email = input.nextLine();

            System.out.print("Enter the student Course: ");
            String Course = input.nextLine();

            // Save to HashMap
            HashMap<String, String> person = new HashMap<>();
            person.put("STUDENT ID", ID);
            person.put("STUDENT NAME", name);
            person.put("STUDENT AGE", Integer.toString(age));
            person.put("STUDENT EMAIL", Email);
            person.put("STUDENT COURSE", Course);

            // Add the person HashMap to the list
            students.add(person);

            // Save to file
            saveStudent(ID, name, age, Email, Course);

            System.out.println("Do you want to add another Student? (yes/no)");
            answer = input.nextLine();
        } while (answer.equalsIgnoreCase("yes"));
    }

    public static void saveStudent(String ID, String name, int age, String Email, String Course) {
        try (FileWriter writer = new FileWriter("credentials.txt", true)) {
            writer.write("ID: " + ID + ", Name: " + name + ", Age: " + age + ", Email: " + Email + ", Course: " + Course + "\n");
        } catch (IOException e) {
            System.out.println("Error saving credentials: " + e.getMessage());
        }
    }

    public static void searchStudent(String search) {
        boolean found = false;
        for (HashMap<String, String> student : students) {
            if (student.get("STUDENT ID").equalsIgnoreCase(search) ||
                student.get("STUDENT NAME").equalsIgnoreCase(search)) {
                System.out.println("===== STUDENT FOUND =====");
                for (String key : student.keySet()) {
                    System.out.println(key + ": " + student.get(key));
                }
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No student found with ID:" + search);
        }
    }

    public static void deleteStudent(String search) {
        boolean deleted = false;
        for (int i = 0; i < students.size(); i++) {
            HashMap<String, String> student = students.get(i);
            if (student.get("STUDENT ID").equalsIgnoreCase(search) ||
                student.get("STUDENT NAME").equalsIgnoreCase(search)) {
                students.remove(i);
                System.out.println("Student record deleted.");
                deleted = true;
                break;
            }
        }
        if (!deleted) {
            System.out.println("No student found with ID or Name: " + search);
        }
    }

    public static void printStudentReport() {
        if (students.isEmpty()) {
            System.out.println("No student records to display.");
            return;
        }
        for (HashMap<String, String> student : students) {
            System.out.println("======== STUDENT RECORD ========");
            for (String key : student.keySet()) {
                System.out.println(key + ": " + student.get(key));
            }
            System.out.println(); // Add spacing between student records
        }
    }
}