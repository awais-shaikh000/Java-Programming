package Module6;

public class finalMethod {
    
    static class University{
        final void ExamRules(){
            System.out.println("Follow University Examination Rules");
        }
    }

    static class College extends University{

    }

    public static void main(String[] args) {
        College c1 = new College();
        c1.ExamRules();
    }
}
