import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;

public class main {
    public static void main(String[] args)
    {

        Student student=new Student("Frank the Tank",101,56);
        try(FileOutputStream fileOut=new FileOutputStream("src/resources/student.ser");
        ObjectOutputStream out=new ObjectOutputStream(fileOut))
        {
            out.writeObject(student);
            System.out.println("Student Object serialized successfully");
        }catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
