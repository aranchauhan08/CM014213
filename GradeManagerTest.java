import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeManagerTest {
    @Test
    public void testStudentCreation() {

        Student student = new Student("Aran", 85);

        assertEquals("Aran", student.getName());
        assertEquals(85, student.getGrade());
    }

    @Test
    public void testAverageGrade() {

        GradeManager manager = new GradeManager();

        manager.addStudent("Aran", 80);
        manager.addStudent("Bob", 90);
        manager.addStudent("Sarah", 70);

        assertEquals(80.0, manager.calculateAverage(), 0.001);
    }

    @Test
    public void testHighestGrade() {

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

        GradeManager manager = new GradeManager();

        assertNull(manager.findHighestGrade());
    }

    @Test
    public void testPassFailBoudnary() {
        Student failedStudent = new Student("Bob", 59);
        Student passedStudent = new Student("Aran", 60);
        Student highStudent = new Student("Sarah", 100);

        assertFalse(failedStudent.hasPassed());
        assertTrue(passedStudent.hasPassed());
        assertTrue(highStudent.hasPassed());
    }
}
