import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager = new StudentManager("students.txt");
        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");

        while (true) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addStudent(manager);
                    case 2 -> listStudents(manager.getAllSorted());
                    case 3 -> searchStudent(manager);
                    case 4 -> updateStudent(manager);
                    case 5 -> deleteStudent(manager);
                    case 0 -> {
                        System.out.println("Data saved. Goodbye.");
                        INPUT.close();
                        return;
                    }
                    default -> System.out.println("Please choose a valid menu option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\\n1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search by name");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
    }

    private static void addStudent(StudentManager manager) {
        int id = readInt("Student ID: ");
        Student student = readStudentDetails(id);
        System.out.println(manager.add(student)
                ? "Student added successfully." : "A student with that ID already exists.");
    }

    private static Student readStudentDetails(int id) {
        System.out.print("Name: ");
        String name = INPUT.nextLine();
        System.out.print("Email: ");
        String email = INPUT.nextLine();
        System.out.print("Course: ");
        String course = INPUT.nextLine();
        return new Student(id, name, email, course);
    }

    private static void searchStudent(StudentManager manager) {
        System.out.print("Enter name to search: ");
        String query = INPUT.nextLine().trim();
        listStudents(manager.searchByName(query));
    }

    private static void updateStudent(StudentManager manager) {
        int id = readInt("Enter student ID to update: ");
        Student details = readStudentDetails(id);
        System.out.println(manager.update(id, details.getName(), details.getEmail(), details.getCourse())
                ? "Student updated successfully." : "Student ID not found.");
    }

    private static void deleteStudent(StudentManager manager) {
        int id = readInt("Enter student ID to delete: ");
        System.out.println(manager.delete(id)
                ? "Student deleted successfully." : "Student ID not found.");
    }

    private static void listStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.printf("%-6s %-22s %-30s %-18s%n", "ID", "NAME", "EMAIL", "COURSE");
        System.out.println("-".repeat(80));
        students.forEach(System.out::println);
        System.out.println("Total records: " + students.size());
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        String value = INPUT.nextLine().trim();
        try { return Integer.parseInt(value); }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a whole number.");
        }
    }
}
