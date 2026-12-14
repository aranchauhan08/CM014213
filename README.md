# CM014213
Digital Artefact Assignment

# Project Overview
The Student Grade Manager is an interactive java application created to allow users to store and manage student records, using their name and grades. Users can then search for individual students, calculate class averages, recall the highest and lowest grade and also generate a pass/fail report.

This program uses a menu interface and includes input error handling to prevent invalid inputs from being entered

The program makes use of many programming concepts such as, arrays, loops, selection statements, methods and objcet-oriented programming.

# Features
The project includes many different features including:

1. Add Student: Allows the user to enter a student's name and grade. Where an empty name entered and a grade outside of 0-100 is rejected instead of giving an error
2. View Students: Displays all the students in the array, if there are no students in the array it will return saying empty list
3. Search Student: Allows the user to search for any student by name. The search was made so that it is not case sensitive, and a user cannot search for an empty name
4. Average Grade: Calculates the average grade of all stored students. This uses two different methods. One to display the average grade and a seperate method to calculate the average grade
5. Highest Grade: Identifies and displays the student with the highest grade. Once again using two seperate functions, one to find the higest grade and one to display the highest grade
6. Lowest Grade: Same as the highest grade but for the lowest grade instead. Still using two different methods
7. Pass/Fail Report: Displays all passing students who scored a mark of 60 or above, followed by all failing students
8. Exit: Lets the user close the application and break the loop

# Running the Program
Requirements are:
1. Java Development Kit (JDK)
2. JUnit 5 for the automated testing in GradeManagerTest.java



# JUnit Tests

The JUnit tests can be run using the two following commands in order in the terminal

1.
javac -cp ".;lib/*" Student.java GradeManager.java GradeManagerTest.java

2.
java -jar lib/junit-platform-console-standalone-1.14.4.jar execute --class-path . --select-class GradeManagerTest