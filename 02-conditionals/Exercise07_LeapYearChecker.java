public class Exercise07_LeapYearChecker {

    public static void main(String[] args) {

        int ano = 2024;

        if (ano % 400 == 0 || ano % 4 == 0 && ano % 100 != 0) {
            System.out.println("Leap year");
        } else {
            System.out.println("Not a leap year");
        }
    }
}