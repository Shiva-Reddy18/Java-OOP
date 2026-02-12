abstract class Evaluation{
    abstract void evaluate();
}

interface Grading{
    void calculateGrade(int marks);
}

class FinalExam extends Evaluation implements Grading{
    void evaluate(){
        System.out.println("evaluation completed");
    }

    public void calculateGrade(int marks){
        if(marks>=90)
            System.out.println("grade a");
        else
            System.out.println("grade b");
    }
}

public class Main14{
    public static void main(String[] args){
        FinalExam fe=new FinalExam();
        fe.evaluate();
        fe.calculateGrade(92);
    }
}
