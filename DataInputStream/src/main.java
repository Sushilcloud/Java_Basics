import com.sun.tools.javac.Main;

import java.io.*;

public class main {
    public static void main(String[] args)
    {
        InputStream fileStream= Main.class.getClassLoader().getResourceAsStream("output.txt");

        if(fileStream==null)
        {
            System.out.println("File not exist");
        }
        try(
                DataInputStream dis=new DataInputStream(fileStream)
        ){
            double doubleValue=dis.readDouble();
            char charValue=dis.readChar();
            int intValue=dis.readInt();
            String stringValue=dis.readUTF();

            System.out.println("Double Value"+doubleValue);
            System.out.println("Char Value"+charValue);
            System.out.println("Int Value"+intValue);
            System.out.println("String Value"+stringValue);


        }catch (IOException e)
        {
            throw new RuntimeException(e);
        }



    }
}
