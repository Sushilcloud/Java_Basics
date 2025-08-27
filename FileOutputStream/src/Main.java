import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {


        String data="Hello, this is a test using FileOutputStream";

        try(FileOutputStream fos =new FileOutputStream
                ("src/output.bin"))
        {
            byte[] bytesArray=data.getBytes();

            fos.write(bytesArray);
            fos.flush();
            System.out.println("Data written successfully");


        }   catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
            catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}