import java.time.LocalDate;

public class Jogador {

    private String nome;
    private LocalDate dataNascimento;
    private double altura;
    private String melhorPe;
    private String posicao;

    public Jogador(String nome, LocalDate dataNascimento, double altura, String melhorPe, String posicao) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.altura = altura;
        this.melhorPe = melhorPe;
        this.posicao = posicao;
    }

    public String getNome() {
        return nome;
    }
    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
    public double getAltura() {
        return altura;
    }
    public String getMelhorPe() {
        return melhorPe;
    }
    public String getPosicao() {
        return posicao;
    }
}
