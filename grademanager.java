
public class GradeManager {
    
    private Student[] students = new Student[100];
    private int studentCount = 0;

    public void addStudent(String name, int grade){
        if (studentCount >= students.length) {
            System.out.println("Student limit reached. Cannot add more students.");
            return;
        }

        students[studentCount] = new Student(name, grade);
        studentCount++;
        System.out.println("Student added successfully");
    }

    public void viewStudents() {
        System.out.println("\nCurrent Students: ");

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.println(
                students[i].getName()
                + " - "
                + students[i].getGrade()
            );
        }
    }
    

    public void searchStudent(String searchName) {
        boolean found = false;

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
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
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("Average Grade: " + calculateAverage());

        // System.out.println("\nAverage Grade:");
        // float average = 0;
        // for (int i = 0; i < studentCount; i++) {
        //     average = average + students[i].getGrade();
        // }
        // average = average / studentCount;
        // System.out.println(average);
    }

    public double calculateAverage() {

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

        Student highest = findHighestGrade();

        if (highest == null) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nHighest Grade: ");
        System.out.println(highest.getName() + " - " + highest.getGrade());
        }

    public Student findHighestGrade() {

        if (studentCount == 0) {
            return null;
        }

        Student highest = students[0];

        for (int i = 1; i < studentCount; i++) {
            if (students[i].getGrade() > highest.getGrade()) {
                highest = students[i];
            }
        }

        return highest;
    }

    public void lowestGrade() {
        
        Student lowest = findLowestGrade();
        
        if (lowest == null) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nLowest Grade: ");
        System.out.println(lowest.getName() + " - " + lowest.getGrade());
    }

    public Student findLowestGrade() {

        if (studentCount == 0) {
            return null;
        }

        Student lowest = students[0];

        for (int i = 1; i < studentCount; i++) {
            if (students[i].getGrade() < lowest.getGrade()) {
                lowest = students[i];
            }
        }

        return lowest;
    }

    public void passFailReport() {
        if(studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nPassed Students:");

        for (int i = 0; i < studentCount; i++) {
            if (students[i].hasPassed()) {
                System.out.println(students[i].getName() + " - " + students[i].getGrade());
            }
        }


        System.out.println("\nFailed Students: ");
        for (int i = 0; i < studentCount; i++) {
            if (!students[i].hasPassed()) {
                System.out.println(students[i].getName() + " - " + students[i].getGrade());
            };
        }
    }

    public int getStudentCount() {
        return studentCount;
    }

}
