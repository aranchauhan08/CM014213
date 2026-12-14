# CM014213
Digital Artefact Assignment

# Project Overview
The Student Grade Manager is an interactive java application created to allow users to store and manage student records, using their name and grades. Users can then search for individual students, calculate class averages, recall the highest and lowest grade and also generate a pass/fail report.

This program uses a menu interface and includes input error handling to prevent invalid inputs from being entered

The program makes use of many programming concepts such as, arrays, loops, selection statements, methods and object-oriented programming.

# Features
The project includes many different features including:

1. Add Student: Allows the user to enter a student's name and grade. Where an empty name entered and a grade outside of 0-100 is rejected instead of giving an error
2. View Students: Displays all the students in the array, if there are no students in the array it will return saying empty list
3. Search Student: Allows the user to search for any student by name. The search was made so that it is not case sensitive, and a user cannot search for an empty name
4. Average Grade: Calculates the average grade of all stored students. This uses two different methods. One to display the average grade and a separate method to calculate the average grade
5. Highest Grade: Identifies and displays the student with the highest grade. Once again using two separate functions, one to find the highest grade and one to display the highest grade
6. Lowest Grade: Same as the highest grade but for the lowest grade instead. Still using two different methods
7. Pass/Fail Report: Displays all passing students who scored a mark of 60 or above, followed by all failing students
8. Exit: Lets the user close the application and break the loop

# Running the Program
Requirements are:
1. Java Development Kit (JDK)
2. JUnit 5 for the automated testing in GradeManagerTest.java

Open the terminal inside the project file and run these two lines

1. javac -d bin src/model/Student.java src/service/GradeManager.java src/app/Main.java
2. java Main


# Project Structure
The program is split into packages, each class has a specific job

src/app/Main.java:
Handles all the user interaction, displays the menu, validates inputs and runs the main loop. It calls from GradeManager in order to perform any methods

src/model/Student.java:
Represents as an individual student. Stores the student's name and grade, and has a method to determine whether the student passes or fails, which returns as True or False

src/service/GradeManager.java
Manages all student records using an array with a capacity of 100 students. Contains all the methods for adding, viewing, searching, calculating, highest and lowest grades, and generating the pass/fail report

test/GradeManagerTest.java
Contains automated JUnit tests which are used to verify that everything in the code works including boundary conditions, like testing that adding a 101st student does not break the program

TestSheet
Contains the manual test plan, including test inputs, expected results, actual results and if the test passed or failed. Also includes a screenshot of the JUnit tests all succeeding


# Testing
The app has been tested using both manual and automated JUnit tests.

Manual Testing:
A manual test plan is in TestSheet
The plan covers:
1. Normal inputs
2. Invalid inuts
3. Boundary values
4. Empty student lists
5. Searching for students
6. Calculating the grade
7. Pass/Fail reporting

Automated Testing
JUnit 5 was used to automatically test important functionalities.
I used 7 tests:
1. Average grade test
2. Pass fail boundary test
3. Student creation test
4. Lowest grade test
5. Highest grade test with no students in list
6. Student limit test
7. Highest grade test

# JUnit Tests
The JUnit tests can be run using the two following commands in order in the terminal
1. javac -cp "lib/*" -d bin src/model/Student.java src/service/GradeManager.java src/app/Main.java test/GradeManagerTest.java
2. java -jar lib/junit-platform-console-standalone-1.14.4.jar execute --class-path bin --select-class GradeManagerTest


# Github Link
https://github.com/aranchauhan08/CM014213

Also added a file called GitHistory.txt which is a text file showing all my commits timestamped
