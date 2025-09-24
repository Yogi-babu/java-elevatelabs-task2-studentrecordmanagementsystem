import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private double marks;
    
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }
    public void setName(String name) { this.name = name; }
    public void setMarks(double marks) { this.marks = marks; }
    
    public String getGrade() {
        return marks >= 90 ? "A" : marks >= 80 ? "B" : marks >= 60 ? "C" : "F";
    }
    
    @Override
    public String toString() {
        return "ID:" + id + " | " + name + " | Marks:" + marks + " | Grade:" + getGrade();
    }
}

public class StudentRecordManagementSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static int nextId = 1;
    
    public static void main(String[] args) {
        // Sample data
        students.add(new Student(nextId++, "Alice", 85.5));
        students.add(new Student(nextId++, "Bob", 92.0));
        
        System.out.println("=== STUDENT RECORD MANAGEMENT SYSTEM ===");
        
        while (true) {
            System.out.println("\n1.Add 2.View All 3.Update 4.Delete 5.Search 6.Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
            
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAll(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: searchStudent(); break;
                case 6: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Marks: ");
        double marks = sc.nextDouble();
        students.add(new Student(nextId++, name, marks));
        System.out.println("Student added successfully!");
    }
    
    private static void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No records found!");
            return;
        }
        System.out.println("\n=== ALL STUDENTS ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }
    
    private static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        Student student = findById(id);
        if (student != null) {
            System.out.print("New name: ");
            student.setName(sc.nextLine());
            System.out.print("New marks: ");
            student.setMarks(sc.nextDouble());
            System.out.println("Updated: " + student);
        } else {
            System.out.println("Student not found!");
        }
    }
    
    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        Student student = findById(id);
        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }
    
    private static void searchStudent() {
        System.out.print("Search name: ");
        String searchName = sc.nextLine().toLowerCase();
        System.out.println("\n=== SEARCH RESULTS ===");
        boolean found = false;
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(searchName)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("No matching students found!");
    }
    
    private static Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }
}