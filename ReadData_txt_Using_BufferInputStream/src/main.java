import com.sun.tools.javac.Main;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;


    public class main {
        public static void main(String[] args)
        {
            InputStream fileStream= Main.class.getClassLoader().getResourceAsStream("output.txt");

            if(fileStream==null)
            {
                System.out.println("File not exist");
            }
            try(
                    BufferedInputStream bis=new BufferedInputStream(fileStream)
            ){
              int data;
              while((data=bis.read())!=-1)
              {
                  System.out.print((char) data);
              }

            }catch (IOException e)
            {
                throw new RuntimeException(e);
            }



        }
    }


