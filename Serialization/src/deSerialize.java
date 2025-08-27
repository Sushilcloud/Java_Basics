import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.Arrays;

public class deSerialize {
    public static void main(String[] args)
    {
        try(FileInputStream fileIn=new FileInputStream("src/resources/student.ser");

            ObjectInputStream in=new ObjectInputStream(fileIn)
        ){

            Student deserializedStudent=(Student) in.readObject();
            System.out.println("Deserialization was successfull");
            deserializedStudent.displayStudentDetails();
        }catch (Exception e)
        {

        }
    }
}
