//  The Student class represents an individual student. 
//  In which the students name and grade are stored and also gives 
//  the method to access the name and grade and also to check whether 
//  they have passed

public class Student {

    //I used private fields here so that other classes are unable to modify the students data 
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    //  I have set the pass mark at 60 marks, 
    //  this boolean method was added so that other parts of the program 
    //  can easily call the method and receive a true or false return on 
    //  whether the Student has passed or failed
    public boolean hasPassed() {
        return grade >= 60;
    }
    
}