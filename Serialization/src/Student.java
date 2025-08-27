import java.io.Serializable;

public class Student implements Serializable {

    private String name;
    private int rollNumber;
    private int age;

    // constructor
    public Student(String name,int rollNumber, int age)
    {
        this.name=name;
        this.age=age;
        this.rollNumber=rollNumber;

    }

    //Getter
    public String getName()
    {
        return name;
    }

    public int getRollNumber()
    {
        return rollNumber;
    }

    public int getAge()
    {
        return age;
    }

    //Method for Display student details
    public void displayStudentDetails()
    {
        System.out.printf("Name"+name);
        System.out.printf("Roll Number"+rollNumber);
        System.out.printf("Age"+age);
    }
}
