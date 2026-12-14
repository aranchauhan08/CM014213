package app;

import java.util.Scanner;
import service.GradeManager;

//  The Main class handles user interaction and controls the program
//  It displays the menu, collects and checks user inputs,
//  Calling from GradeManager to manage student records.

public class Main {
    //  One scanner is shared across all the methods in main to avoid
    //  creating multiple input readers for System.in
    static Scanner scanner = new Scanner(System.in);

    //  One GradeManager object is used throughout the program so the student
    //  records are kept stored between menu selections in the main program
    static GradeManager manager = new GradeManager();
    
    

    public static void main(String[] args) {
        //  Starts the program and repeatedly displays the menu
        //  The while loop keeps the program running until the user selects option
        //  8 from the menu which changes the boolean running from true to false
        boolean running = true;

        while (running) {
            System.out.print("======Student Grade Manager========\n\n     [1] Add Student\n     [2] View Students\n     [3] Search Student\n     [4] Average Grade\n     [5] Highest Grade\n     [6] Lowest Grade\n     [7] Pass/Fail Report\n     [8] Exit\n");
            
            //  This checks that the menu input is an integer before reading it so that
            //  the user is not met with an error message if they enter a string
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number between 1 and 8.");
                scanner.nextLine();
                continue;
            }
            int menuChoice = scanner.nextInt();
            scanner.nextLine();
            
            //  The switch statement calls the method matching the user's choice
            //  Each case uses break; so that following menu choices do not run after the user picks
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
        //  This collects and checks the users name and grade is correct before passing
        //  it to GradeManager to store in the array
        String name;
        

        //  This do while loop makes sure the user enters a name
        do {
            System.out.print("Enter student name: ");
            //  .trim() removes surrounding spaces, so any names which are just " " 
            //  or an empty name are rejected
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Student name cannot be empty.");
            }
        } while (name.isEmpty());
        


        int grade;
        //  Repeats requesting a grade until a valid integer between 0 - 100
        //  is entered. Invalid input is rejected instead of letting the program crash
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
        //  Calls GradeManager to display all the stored students
        //  All students are stored in GradeManager to avoid keeping 
        //  two separate lists in different files
        manager.viewStudents();
    }

    public static void searchStudent() {
        //  Collects the name to search for and rejects any empty input
        String searchName;
        do {
            System.out.println("Enter student name to search: ");
            searchName = scanner.nextLine().trim();

            if (searchName.isEmpty()) {
                System.out.println("Search name cannot be empty.");
            }
        } while (searchName.isEmpty());
        //  The actual search is performed by GradeManager so Main.java only handles
        //  user interaction
        manager.searchStudent(searchName);
    }


    // These methods call for all calculations and reports to come from
    // GradeManager, to keep user interaction on Main and storage and calculations
    // in GradeManager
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

