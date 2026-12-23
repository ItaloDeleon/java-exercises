public class Exercise15_FinalPriceCalculator {

    public static void main(String[] args){

        double productPrice = 150.0;
        double discountPercentage = 20.0;
        int quantity = 2;
        double originalTotalPrice = quantity * productPrice;
        double discountAmount = (originalTotalPrice * discountPercentage) / 100;
        double finalPrice = originalTotalPrice - discountAmount;

        System.out.println("Product Price: " + productPrice);
        System.out.printf("Discount Percentage: %.1f%%%n" , discountPercentage);
        System.out.println("Original Total: " + originalTotalPrice);
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Final Price: " + finalPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Final Purchase Total: " + quantity * finalPrice);
    }
}