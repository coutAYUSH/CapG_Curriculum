package StudentMangement;

import java.util.*;

public class StudentService {
  //  Set<StudentData> studentList = new HashSet<>();
    Map<String, StudentData> studentDataMap = new HashMap<>();
    List<StudyMaterialData> studyMaterialDataList = new ArrayList<>();

    public void register(String name, String rollno, String course){
        if(name.length()==0 || rollno.length()==0 || course.length()==0){
            System.out.println("Incomplete data");
            return;
        }

        studentDataMap.put(rollno, new StudentData(name,rollno,course));
    }

    public void addResult(String rollno, int sem, int marks){
           if(!studentDataMap.containsKey(rollno)){
               System.out.println("Student does not exist ");
               return;
           }

           StudentData obj = studentDataMap.get(rollno);

           obj.reslist.add(new ExamData(sem,marks));
           studentDataMap.put(rollno,obj);

    }


    public int getTotalMarks(String rollno){

        if(!studentDataMap.containsKey(rollno)){
            System.out.println("Student does not exist ");
            return -1;
        }
         int res = 0;
        StudentData obj = studentDataMap.get(rollno);

        for(ExamData i : obj.reslist){
            res += i.marks;
        }

        return res;
    }

    public void uploadMaterial(String title, String subject, String uploadedBy, String filePath){

        if(title.length() == 0 || subject.length() ==0 || uploadedBy.length() ==0 || filePath.length() ==0){
            System.out.println("Incomplete creds! ");
            return;
        }

        studyMaterialDataList.add(new StudyMaterialData(title,subject,uploadedBy,filePath));

    }





}
