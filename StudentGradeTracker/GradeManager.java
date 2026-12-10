
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class GradeManager {
    private ArrayList<Student> students;
    private Scanner sc;

    public GradeManager() {
        students = new ArrayList<>();
        sc = new Scanner(System.in);
        loadRecords();
    }

    public void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjects;

        try {
            subjects = Integer.parseInt(sc.nextLine());
            if (subjects <= 0) {
                System.out.println("Invalid number of subjects!");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            return;
        }

        Student student = new Student(id, name);

        for (int i = 1; i <= subjects; i++) {
            try {
                System.out.print("Enter marks for Subject " + i + ": ");
                double mark = Double.parseDouble(sc.nextLine());

                if (mark < 0 || mark > 100) {
                    System.out.println("Marks must be between 0 and 100!");
                    i--;
                    continue;
                }

                student.addMarks(mark);
            } catch (NumberFormatException e) {
                System.out.println("Enter valid marks!");
                i--;
            }
        }

        students.add(student);
        saveRecords();
        System.out.println("Student added successfully!");
    }

    private Student findStudent(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student student : students) {
            System.out.println("\nStudent ID: " + student.getStudentId());
            System.out.println("Name: " + student.getName());
            System.out.printf("Total Marks: %.2f%n", student.getTotal());
            System.out.printf("Average: %.2f%n", student.getAverage());
            System.out.printf("Highest Marks: %.2f%n", student.getHighest());
            System.out.printf("Lowest Marks: %.2f%n", student.getLowest());
            System.out.println("Grade: " + student.getGrade());
        }
    }

    public void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        String id = sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nStudent Details");
        System.out.println("ID: " + student.getStudentId());
        System.out.println("Name: " + student.getName());
        System.out.printf("Average: %.2f%n", student.getAverage());
        System.out.println("Grade: " + student.getGrade());
    }

    public void saveRecords() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))) {
            for (Student student : students) {
                writer.println(student.getStudentId() + "|"
                        + student.getName() + "|"
                        + String.join(",", student.getMarks().stream()
                        .map(String::valueOf).toArray(String[]::new)));
            }
            System.out.println("Records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving records!");
        }
    }

    private void loadRecords() {
        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length != 3) continue;

                Student student = new Student(data[0], data[1]);

                if (!data[2].isEmpty()) {
                    String[] marks = data[2].split(",");

                    for (String mark : marks) {
                        student.addMarks(Double.parseDouble(mark));
                    }
                }

                students.add(student);
            }

            System.out.println("Student records loaded successfully!");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records!");
        }
    }

    public void start() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("       STUDENT GRADE TRACKER");
            System.out.println("====================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Save Records");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    displayStudents();
                    break;
                case "3":
                    searchStudent();
                    break;
                case "4":
                    saveRecords();
                    break;
                case "5":
                    saveRecords();
                    System.out.println("Thank you for using Student Grade Tracker!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}



