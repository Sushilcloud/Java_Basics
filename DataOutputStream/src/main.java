import java.io.*;

public class main {

            public static void main(String[] args)
            {
                String data="Hi my name is sushil godiyal";

                try(FileOutputStream fos=new FileOutputStream
                        ("src/output.txt");

                    //BufferedOutputStream bos=new BufferedOutputStream(fos))
                    DataOutputStream dos=new DataOutputStream(fos))

                {
                    byte[] bytesArray=data.getBytes();

                    dos.size();
                    dos.writeDouble(3.14);
                    dos.writeChar('A');
                    dos.writeInt(42);
                    dos.writeUTF("This is a string");
                    dos.flush();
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

