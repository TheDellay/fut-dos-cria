import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean noAplicativo = true;

        while (noAplicativo) {
            System.out.println("Bem vindo(a) ao Fut dos Cria");
            System.out.println("1 - Futebol");
            System.out.println("2 - Fechar o Aplicativo");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu Futebol");
                    break;
                case 2:
                    System.out.println("Fechar o Aplicativo");
                    noAplicativo = false;
                    break;
                default:
                    System.out.println("Opção invalida!");
            }
        }
    }
}
