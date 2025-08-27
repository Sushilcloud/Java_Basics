import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args)
    {
        // Create a new File
        String filePath="src/newFile.txt";

        // Rename file
        String fileRename="src/newFileChanged.txt";
        File file=new File(filePath);
        if(file.exists())
        {
            System.out.println("File Exist");
        }else
        {
            System.out.println("File does not exist");
            try{
                if(file.createNewFile())
                {
                    System.out.println("File Create"+file.getName());
                }else {
                    System.out.println("Failed to create file");
                }
            }catch (IOException e)
            {
                System.out.println("An error occured while creating file");
                e.printStackTrace();
            }
        }



        System.out.println("File name"+file.getName());
        System.out.println("File Patch"+file.getPath());


        // Rename file name
        File fileNameChanged=new File(fileRename);
        if(file.renameTo(fileNameChanged))
        {
            System.out.println("File Renamed"+fileNameChanged.getName());
        }else {
            System.out.println("File rename failed");
        }
        // Rename file name

        /* // Delete file
        if(fileNameChanged.delete())
        {
            System.out.println("File Detailed"+fileNameChanged.getName());
        }else {
            System.out.println("File detetion failed");
        }
        */
    }
}
