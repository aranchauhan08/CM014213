package service;
//  The GradeManager class is responsible for storing and managing 
//  student records. It provides all the methods to add, search, 
//  display and all the calculations to do with their grades.

import model.Student;

public class GradeManager {
    
    //This array used to store up to 100 Student Objects
    private Student[] students = new Student[100];
    //  studentCount is used to track how many of the 100 spaces 
    //  inside the array are currently being used
    private int studentCount = 0;

    public void addStudent(String name, int grade) {
        //  Adds a new student to the array

        //  This if statement is a capacity check to see if the 
        //  student array is full, so that the user cannot add a 101st 
        //  student and so you do not get an error for the index being out of range
        if (studentCount >= students.length) {
            System.out.println("Student limit reached. Cannot add more students.");
            return;
        }

        students[studentCount] = new Student(name, grade);
        studentCount++;
        System.out.println("Student added successfully");
    }

    public void viewStudents() {
        //Displays all stored students in the array

        //This checks if the array is empty and prevents displaying a blank report
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nCurrent Students: ");
        //  studentCount ensures that only occupied spaces within the student array 
        //  are read and printed
        for (int i = 0; i < studentCount; i++) {
            System.out.println(
                students[i].getName()
                + " - "
                + students[i].getGrade()
            );
        }
    }
    

    public void searchStudent(String searchName) {
        //Searches the stored students by name
        boolean found = false;

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {

            //  equalsIgnoreCase() means the search is not search for the name is not
            //  case sensitive
            //  The search stops at the first match to avoid unnecessary comparisons
            if (students[i].getName().equalsIgnoreCase(searchName)) {
                System.out.println("\nStudent Found:");
                System.out.println(
                    students[i].getName()
                    + " - "
                    + students[i].getGrade()
                );
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }

    public void averageGrade() {
        //  Displays the class average
        //  The calculation for the average is handled by a separate method so the logic
        //  can be used by the menu and automated tests
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("Average Grade: " + calculateAverage());
    }

    public double calculateAverage() {
        //  Calculates the average by adding all stored grades and then
        //  dividing the total by the number of students;

        //  Returns 0 if the list is empty to avoid dividing by 0
        if (studentCount == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < studentCount; i++) {
            total += students[i].getGrade();
        }

        return total / studentCount;
    } 


    public void highestGrade() {
        //  Displays the student with the highest grade
        //  Uses findHighestGrade() to keep calculation and output separate
        Student highest = findHighestGrade();

        if (highest == null) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nHighest Grade: ");
        System.out.println(highest.getName() + " - " + highest.getGrade());
        }

    public Student findHighestGrade() {
        //Returns null if no students have been added yet
        if (studentCount == 0) {
            return null;
        }
        //  Starts with the first student as the highest
        Student highest = students[0];

        //  Each remaining grade is compared against the current highest
        //  updating the result whenever a higher grade is found
        for (int i = 1; i < studentCount; i++) {
            if (students[i].getGrade() > highest.getGrade()) {
                highest = students[i];
            }
        }

        return highest;
    }

    public void lowestGrade() {
        //  Displays the student with the lowest grade
        //  Uses findLowestGrade() to keep calculations and output separate, same as highestGrade()
        Student lowest = findLowestGrade();
        
        if (lowest == null) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nLowest Grade: ");
        System.out.println(lowest.getName() + " - " + lowest.getGrade());
    }

    public Student findLowestGrade() {
        //Returns null if the student array is empty
        if (studentCount == 0) {
            return null;
        }

        //  Starts with the first student as the lowest
        Student lowest = students[0];

        //  Remaining students are checked for a lower grade, updating lowest when a
        //  lower grade is found
        for (int i = 1; i < studentCount; i++) {
            if (students[i].getGrade() < lowest.getGrade()) {
                lowest = students[i];
            }
        }

        return lowest;
    }

    public void passFailReport() {
        //  Produces a report showing all passing and failng students


        if(studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nPassed Students:");
        //  First loop to show the students who have passed
        for (int i = 0; i < studentCount; i++) {
            //  Uses hasPassed() from the student object to ensure the same pass mark is used
            if (students[i].hasPassed()) {
                System.out.println(students[i].getName() + " - " + students[i].getGrade());
            }
        }


        System.out.println("\nFailed Students: ");
        for (int i = 0; i < studentCount; i++) {
            if (!students[i].hasPassed()) {
                System.out.println(students[i].getName() + " - " + students[i].getGrade());
            }
        }
    }

    public int getStudentCount() {
        //  returns the total StudentCount, added for the use of the JUnit tests
        //  to be able to test for capacity, when you try to add a 101st student
        return studentCount;
    }

}
