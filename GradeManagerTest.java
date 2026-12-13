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
}
