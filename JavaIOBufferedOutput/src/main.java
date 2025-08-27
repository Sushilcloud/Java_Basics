import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.ScatteringByteChannel;

public class main {
    public static void main(String[] args)
    {
        String data="Hi my name is sushil godiyal";

        try(FileOutputStream fos=new FileOutputStream
                ("src/output.txt");

         BufferedOutputStream bos=new BufferedOutputStream(fos))
        {
            byte[] bytesArray=data.getBytes();
            bos.write(bytesArray);
            bos.flush();
            System.out.println("Data written successfully");
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

            catch(IOException e){
                throw new RuntimeException(e);
            }


                    }
    }
