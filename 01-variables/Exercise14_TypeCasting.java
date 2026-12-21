public class Exercise14_TypeCasting {

    public static void main(String[] args){

        double price = 19.99;
        int quantity = 3;
        double totalPrice =  price * quantity;
        int roundedPrice = (int) price;
        double quantityDouble = (double) quantity;

        System.out.println("Original Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + totalPrice);
        System.out.println("Price as Integer: " + roundedPrice);
        System.out.println("Quantity as Double: " + quantityDouble);

    }
}