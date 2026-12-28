public class Exercise02_PositiveOrNegative {

    public static void main(String[] args){

        int numero = -5;

        if (numero > 0) {
            System.out.println("Positive number.");
        } else if (numero < 0) {
            System.out.println("Negative number.");
        } else {
            System.out.println("The number is zero.");
        }
    }
}