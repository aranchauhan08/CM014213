import java.util.Scanner;

public class Main {
    static Student[] students = new Student[100];
    static int studentCount = 0;
    static GradeManager manager = new GradeManager();
    
    

    public static void main(String[] args) {
        boolean running = true;

        while (running) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("======Student Grade Manager========\n\n     [1] Add Student\n     [2] View Students\n     [3] Search Student\n     [4] Average Grade\n     [5] Highest Grade\n     [6] Lowest Grade\n     [7] Pass/Fail Report\n     [8] Exit\n");
        
        if (!scanner.hasNextInt()) {
            System.out.println("Please enter a number between 1 and 8.");
            scanner.nextLine();
            continue;
        }
        int menuChoice = scanner.nextInt();

        switch (menuChoice) {
            case 1:
                addStudent();
                break;
            case 2:
                viewStudents();
                break;
            case 3:
                searchStudent();
                break;
            case 4:
                averageGrade();
                break;
            case 5:
                highestGrade();
                break;
            case 6:
                lowestGrade();
                break;
            case 7:
                passFailReport();
                break;
            case 8:
                running = false;
                System.out.println("Goodbye");
                break;
            default:
                System.out.println("Invalid option.");

        }
        }
    }
    
    public static void addStudent() {

        if (studentCount >= students.length) {
            System.out.println("Student limit reached. Cannot add more students.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        String name;


        do {
            System.out.print("Enter student name: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Student name cannot be empty.");
            }
        } while (name.isEmpty());
        


        int grade;
        while (true) {
            System.out.print("Enter student grade (0-100): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number: ");
                scanner.next();
                continue;
            }

            grade = scanner.nextInt();
            scanner.nextLine();
            
            if (grade >= 0 && grade <= 100) {
                break;
            }
            System.out.println("Grade must be between 0 and 100.");

        }

        manager.addStudent(name, grade);
    }

    public static void viewStudents() {
        manager.viewStudents();
    }

    public static void searchStudent() {
        Scanner scanner = new Scanner(System.in);
        String searchName;
        do{
            System.out.println("Enter student name to search: ");
            searchName = scanner.nextLine().trim();

            if (searchName.isEmpty()) {
                System.out.println("Search name cannot be empty.");
            }
        } while (searchName.isEmpty());

        manager.searchStudent(searchName);
    }

    public static void averageGrade() {
        manager.averageGrade();
    }

    public static void highestGrade() {
        manager.highestGrade();
    }

    public static void lowestGrade() {
        manager.lowestGrade();
    }

    public static void passFailReport() {
        manager.passFailReport();
    }
}