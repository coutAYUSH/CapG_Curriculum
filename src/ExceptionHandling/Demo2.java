package ExceptionHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Demo2 {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter folder name ");
            String folder = sc.nextLine();

            File dir = new File(folder);

            if (!dir.exists() || !dir.isDirectory()) {
                throw new FileNotFoundException("The specified path does not exist or is not a directory: " + dir.getAbsolutePath());
            }

            System.out.println("Enter the file name ");



        } catch (FileNotFoundException e) {

        }
    }
}
