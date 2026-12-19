public class Exercise13_SwapVariables {

    public static void main(String[] args){

        int a = 10;
        int b = 20;
        int temp = a;

        System.out.println("Initial Value of a: " + a);
        System.out.println("Initial Value of b: " + b);

        a = b;
        b = temp;

        System.out.println("Final Value of a: " + a);
        System.out.println("Final Value of b: " + b);
    }
}