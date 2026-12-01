import java.util.Scanner;

public class Main {
    static Student[] students = new Student[100];
    static int studentCount = 0;

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student grade: ");
        int grade = scanner.nextInt();

        students[studentCount] = new Student(name, grade);
        studentCount++;

        System.out.println("Student added successfully");

        System.out.println("\nCurrent Students: ");

        for (int i = 0; i < studentCount; i++) {
            System.out.println(
                students[i].getName()
                + " - "
                + students[i].getGrade()
            );
        }
    }
}
