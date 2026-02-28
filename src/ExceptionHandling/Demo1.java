package ExceptionHandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Demo1 {

    public static void main(String[] args) {
        try{

            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\ayush\\IdeaProjects\\Algos\\src\\ExceptionHandling\\f1"));

            StringBuilder sb = new StringBuilder();
            int ch;

            while ((ch = br.read()) != -1) {

                char c = (char) ch;

                if (!Character.isDigit(c)) {
                    throw new IllegalArgumentException(
                            "Invalid character encountered: " + c);
                }

                sb.append(c);

            }

            System.out.println("Valid number: " + sb);

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
