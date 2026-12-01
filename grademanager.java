
public class GradeManager {
    
    private Student[] students = new Student[100];
    private int studentCount = 0;

    public void addStudent(String name, int grade){


        students[studentCount] = new Student(name, grade);
        studentCount++;

        System.out.println("Student added successfully");
    }

    public void viewStudents() {
        System.out.println("\nCurrent Students: ");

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
        System.out.println("\nAverage Grade:");
        float average = 0;
        for (int i = 0; i < studentCount; i++) {
            average = average + students[i].getGrade();
        average = average / studentCount;
        }
        System.out.println(average);

    }
}
