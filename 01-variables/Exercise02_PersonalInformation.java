import java.util.Scanner;
public class Exercise02_PersonalInformation {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Digite sua altura: ");
        double altura = sc.nextDouble();
        sc.nextLine();

        System.out.println("Digite sua cidade: ");
        String cidade = sc.nextLine();

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Cidade: " + cidade);

        sc.close();

    }
}