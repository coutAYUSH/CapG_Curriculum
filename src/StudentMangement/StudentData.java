package StudentMangement;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StudentData {
    public String name;
    public String rollno;
    public String course;
    public Set<ExamData> reslist;
    public boolean loggedIn;

    StudentData(String name, String rollno, String course){
        this.name = name;
        this.rollno = rollno;
        this.course = course;
        this.loggedIn = false;
        reslist = new HashSet<>();
    }

    public String getName(){
        return this.name;
    }

    public String getCourse(){
        return this.getCourse();
    }

    public String rollNo(){
        return this.rollno;
    }


}
