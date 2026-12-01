import java.util.Scanner;

public class Main {
    static Student[] students = new Student[100];
    static int studentCount = 0;
    static GradeManager manager = new GradeManager();
    

    public static void main(String[] args) {
        addStudent();
        viewStudents();
    }
    
    public static void addStudent() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student grade: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number: ");
            scanner.next();
        }
        int grade = scanner.nextInt();

        manager.addStudent(name, grade);       
    }

    public static void viewStudents() {
        manager.viewStudents();
    }
}
