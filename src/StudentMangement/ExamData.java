package StudentMangement;

public class ExamData {
    public int sem;
    public double marks;

    ExamData(int sem,int marks){
        this.sem = sem;
        this.marks = marks;
    }

    public int getSem(){
        return this.sem;
    }

    public double getMarks(){
        return this.marks;
    }
}


