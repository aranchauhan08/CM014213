//package test;

import model.Student;
import service.GradeManager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

//  This class contains automated JUnit tests for the student and GradeManager
//  classes. The tests check calculations, student information and that boundary
//  conditions all behave correctly as expected

public class GradeManagerTest {
    @Test
    public void testStudentCreation() {
        //  Checks the Student constructor correctly stores the given name and grade
        Student student = new Student("Aran", 85);

        //  assertEquals, checks that the student returns the expected value
        assertEquals("Aran", student.getName());
        assertEquals(85, student.getGrade());
    }

    @Test
    public void testAverageGrade() {
        //  Tests the average calculation using 3 different grades, same grades I used in the manual testing
        GradeManager manager = new GradeManager();

        manager.addStudent("Aran", 80);
        manager.addStudent("Bob", 90);
        manager.addStudent("Sarah", 70);

        //The expected average is 80
        assertEquals(80.0, manager.calculateAverage(), 0.001);
    }

    @Test
    public void testHighestGrade() {
        //  Checks that the highest grade method returns the correct highest grade
        GradeManager manager = new GradeManager();

        manager.addStudent("Aran", 80);
        manager.addStudent("Bob", 90);
        manager.addStudent("Sarah", 70);

        Student highest = manager.findHighestGrade();

        assertNotNull(highest);
        assertEquals("Bob", highest.getName());
        assertEquals(90, highest.getGrade());
    }
    
    @Test
    public void testLowestGrade() {
        //  Checks that the lowest grade method returns the correct lowest grade
        GradeManager manager = new GradeManager();

        manager.addStudent("Aran", 80);
        manager.addStudent("Bob", 90);
        manager.addStudent("Sarah", 70);

        Student lowest = manager.findLowestGrade();

        assertNotNull(lowest);
        assertEquals("Sarah", lowest.getName());
        assertEquals(70, lowest.getGrade());
    }

    @Test
    public void testHighestGradeWithNoStudents() {
        //  Tests the edge case when no students have been added
        GradeManager manager = new GradeManager();
        
        //  The method should return null instead of attempting to access an array which is empty
        assertNull(manager.findHighestGrade());
    }

    @Test
    public void testPassFailBoundary() {
        //  Tests the pass/fail boundary of 60 using grade 59, 60 and 100
        Student failedStudent = new Student("Bob", 59);
        Student passedStudent = new Student("Aran", 60);
        Student highStudent = new Student("Sarah", 100);
        //  This verifies that 59 fails, whilst 60 passes
        assertFalse(failedStudent.hasPassed());
        assertTrue(passedStudent.hasPassed());
        assertTrue(highStudent.hasPassed());
    }

    @Test
    public void testStudentLimit() {
        //  Tests the maximum capacity of the student array which is 100 students
        GradeManager manager = new GradeManager();

        for (int i = 1; i <= 100; i++) {
            manager.addStudent("Student" + i, 80);
        }

        //  This checks that after 100 students are added, the StudentCount is equal to 100
        assertEquals(100, manager.getStudentCount());

        manager.addStudent("Student101", 80);
        
        //  This checks that when the user attempts to add a 101st student
        //  The studentCount remains at 100 as the new student is not added
        assertEquals(100, manager.getStudentCount());
    }
}
