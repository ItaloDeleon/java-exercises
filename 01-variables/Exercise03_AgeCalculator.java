import java.util.Scanner;

public class Exercise03_AgeCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua Idade: ");
        int idade = sc.nextInt();

        System.out.println("Digite a quantidade de anos para o cálculo:");
        int anosAdicionais = sc.nextInt();

        int idadeFutura = idade + anosAdicionais;

        System.out.println("Sua idade é: " + idade);
        System.out.println("Idade em " + anosAdicionais + " anos: " + idadeFutura);

        sc.close();
    }
}