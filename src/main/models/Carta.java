package models;

public class Carta {

    private String descricao;
    private EfeitoCarta efeito;

    public Carta(String descricao, EfeitoCarta efeito) {
        if (descricao == null || descricao.isBlank() || efeito == null) {
            throw new IllegalArgumentException("Carta inválida.");
        }

        this.descricao = descricao;
        this.efeito = efeito;
    }

    public void executar(Jogador jogador, ContextoCasa contexto) {

        if (jogador == null || contexto == null) {
            throw new IllegalArgumentException("Jogador e contexto são obrigatórios.");
        }
        efeito.executar(jogador,contexto);
    }

    public String getDescricao() {
        return descricao;
    }
}
