import java.io.File;

public class main {
    public static void main(String[] args)
    {
        String dirPath="src/resources/file";

        File dir=new File(dirPath);
        if (!dir.exists())
        {
            if(dir.mkdir())
            {
                System.out.printf("Directory Created"+dir.getName());
            }else {
                System.out.printf("Failed to create directory");
            }

        }else {
            System.out.printf("Directory already created");
        }
    }
}
