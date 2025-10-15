import java.io.*;
import java.util.*;

public class StudentManagement {
    private static final String FILE = "students.csv";
    private static List<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        load();
        while(true) {
            System.out.println("\n=== Student Grade Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add/Update Marks");
            System.out.println("3. View All Students");
            System.out.println("4. Save & Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();
            switch(choice) {
                case "1": addStudent(); break;
                case "2": addMarks(); break;
                case "3": viewStudents(); break;
                case "4": save(); System.out.println("Saved. Bye!"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Roll Number: "); String roll = sc.nextLine();
        students.add(new Student(name, roll));
        System.out.println("Student added.");
    }

    private static void addMarks() {
        System.out.print("Enter Roll Number: "); String roll = sc.nextLine();
        Student s = students.stream().filter(st -> st.getRollNumber().equals(roll)).findFirst().orElse(null);
        if (s == null) { System.out.println("Student not found."); return; }
        System.out.print("Enter Subject: "); String sub = sc.nextLine();
        System.out.print("Enter Marks: "); int mark = Integer.parseInt(sc.nextLine());
        s.addMark(sub, mark);
        System.out.println("Marks updated.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) { System.out.println("No students yet."); return; }
        students.forEach(System.out::println);
    }

    private static void load() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                Student s = Student.fromCSV(line);
                if (s != null) students.add(s);
            }
        } catch (IOException e) { System.out.println("Failed to load: " + e.getMessage()); }
    }

    private static void save() {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(FILE))) {
            for (Student s : students) w.write(s.toCSV() + "\n");
        } catch (IOException e) { System.out.println("Failed to save: " + e.getMessage()); }
    }
}
