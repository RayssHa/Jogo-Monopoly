package models;

public abstract class Casa {

    private String nome;
    private int posicao;

    public Casa (String nome, int posicao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        if (posicao < 0) {
            throw new IllegalArgumentException("Posição inválida.");
        }
        this.nome = nome;
        this.posicao = posicao;
    }
    public abstract void executarAcao(
            Jogador jogador,
            ContextoCasa contexto
    );

    public String getNome() {
        return nome;
    }

    public int getPosicao() {
        return posicao;
    }
}
