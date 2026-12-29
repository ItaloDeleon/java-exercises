public class Exercise06_GradeClassification {

    public static void main(String[] args){

        double nota = 8.5;

        if (nota >= 9.0) {
            System.out.println("Excellent");
        } else if (nota >= 7.0) {
            System.out.println("Good");
        } else if (nota >= 5.0) {
            System.out.println("Average");
        } else {
            System.out.println("Poor");
        }
    }
}