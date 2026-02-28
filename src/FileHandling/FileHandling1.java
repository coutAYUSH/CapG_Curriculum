package FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* Using Byte Streams
  -> Uses InputStream to read from the file
  -> Uses Output Stream to write to the file
 */

public class FileHandling1 {

    public static void main(String[] args)  {

        try {

            FileInputStream fis = new FileInputStream("C:\\Users\\ayush\\IdeaProjects\\Algos\\src\\FileHandling\\sample");

            int ch;

            while((ch = fis.read()) != -1){
                if(ch % 2 == 0){
                    System.out.print((char) ch);
                }
            }




        }catch (IOException e){
            e.printStackTrace();
        }



    }
}
