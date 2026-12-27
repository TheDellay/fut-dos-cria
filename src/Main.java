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
                    int sair;
                    do {
                        System.out.println("Deseja realmente fechar o aplicativo?\n 1 - Sim\n 2 - Não");
                        sair = sc.nextInt();

                        if (sair != 1 && sair != 2) {
                            System.out.println("Opção inválida!");
                        }
                    } while (sair != 1 && sair != 2);

                    if (sair == 1) {
                        noAplicativo = false;
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
