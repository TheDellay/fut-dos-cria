import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Jogador> jogadores = new ArrayList<>();
        boolean noAplicativo = true;

        while (noAplicativo) {
            System.out.println("Bem vindo(a) ao D'Cria Sports");
            System.out.println("1 - Futebol");
            System.out.println("2 - Ver jogadores cadastrados");
            System.out.println("3 - Fechar o Aplicativo");
            int opcao = sc.nextInt();
            sc.nextLine(); //Limpa a sobra do ENTER após a linha acima


            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu Futebol");

                    System.out.println("Digite seu nome: ");
                    String nomeJogador = sc.nextLine();

                    System.out.println("Digite o dia do seu nascimento:");
                    int diaNascimento = sc.nextInt();
                    System.out.println("Digite seu mês de nascimento:");
                    int mesNascimento = sc.nextInt();
                    System.out.println("Digite seu ano de nascimento:");
                    int anoNascimento = sc.nextInt();

                    System.out.println("Digite sua altura: (Ex.: 1,75)");
                    double altura = sc.nextDouble();

                    System.out.println("Qual seu melhor pé? \n1-Destro \n2-Canhoto \n3-Ambidestro");
                    String melhorPe = sc.next();
                    switch (melhorPe) {
                        case "1":
                            melhorPe = "Destro";
                            break;
                        case "2":
                            melhorPe = "Canhoto";
                            break;
                        case "3":
                            melhorPe = "Ambidestro";
                            break;
                        default:
                            melhorPe = "Não informado.";
                            break;
                    } sc.nextLine(); //Limpa a sobra do ENTER após a linha acima

                    System.out.println("Posição onde joga: \n1-Goleiro \n2-Linha");
                    String posicao = sc.nextLine();
                    switch (posicao) {
                        case "1":
                            posicao = "Goleiro";
                            break;
                        case "2":
                            posicao = "Linha";
                            break;
                        default:
                            posicao = "Não informado.";
                    }


                    Jogador jogador1 = new Jogador(nomeJogador, LocalDate.of(anoNascimento, mesNascimento, diaNascimento), altura, melhorPe, posicao);
                    jogadores.add(jogador1);
                    System.out.println("Novo jogador registrado!" +
                            "\nNome: " +jogador1.getNome() +
                            "\nData de nascimento: " + jogador1.getDataNascimento() +
                            "\nAltura: " + jogador1.getAltura() +
                            "\nMelhor pé: " +jogador1.getMelhorPe() +
                            "\nPosição: " + jogador1.getPosicao());
                    System.out.println("No momento há " + jogadores.size() + " jogadores cadastrados.");
                    break;

                case 2:
                    System.out.println("Lista de jogadores:");
                    if (!jogadores.isEmpty()) {
                        for (Jogador jogador : jogadores) {
                            System.out.println("Nome: " + jogador.getNome());
                        }
                } else {
                        System.out.println("Nenhum jogador registrado.");
                    }
                    break;

                case 3:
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
