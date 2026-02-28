package JavaSerialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SeriziableExample1  {

    public static void main(String[] args) {

        try(
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("text1.bin"));
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("text1.bin"));
                ){

            Student1 s1 = new Student1("Ayush", "male");




            oos.writeObject(s1);

            oos.close();


            System.out.println("Data written ");




           Student1 obj = (Student1) ois.readObject();

            System.out.println(obj);







        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
