public class Exercise08_VotingEligibility {

    public static void main(String[] args) {

        int idade = 17;

        if (idade < 16) {
            System.out.println("Not eligible to vote");
        } else if ((idade >= 16 && idade <= 17) || idade > 70) {
            System.out.println("Optional vote");
        } else {
            System.out.println("Mandatory vote");
        }
    }
}