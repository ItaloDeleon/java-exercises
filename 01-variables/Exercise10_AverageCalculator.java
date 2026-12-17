public class Exercise10_AverageCalculator {

    public static void main(String[] args){

        double grade1 = 7.5;
        double grade2 = 8.0;
        double grade3 = 9.0;
        double average = (grade1 + grade2 + grade3) / 3.0;

        System.out.println("Grade 1: " + grade1);
        System.out.println("Grade 2: " + grade2);
        System.out.println("Grade 3: " + grade3);
        System.out.printf("Average: %.2f%n", average);
    }
}