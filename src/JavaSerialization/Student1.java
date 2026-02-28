package JavaSerialization;

import java.io.Serializable;

public class Student1 implements Serializable {
    String name;
    String gender;

    public Student1(String name, String gender){
        this.name = name;
        this.gender = gender;
    }


    public String toString() {
        return name + " " + gender;
    }
}
