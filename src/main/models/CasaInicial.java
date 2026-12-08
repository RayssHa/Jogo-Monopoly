package models;

import java.math.BigDecimal;

public class CasaInicial extends Casa{
    //essa classe foi a solução para determinar recompensa caso o jogador passe por todas as casas
    private BigDecimal recompensa;

    public CasaInicial( int posicao, BigDecimal recompensa) {
        super("Inicial", posicao);
        if (recompensa == null ||recompensa.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Recompensa inválida.");
        }
        this.recompensa = recompensa;
    }

    @Override
    public void executarAcao(Jogador jogador, ContextoCasa contexto) {
        System.out.println(jogador.getNome() + " está na casa Inicial.");

        contexto.receberRecompensa(jogador, recompensa);
    }

    public BigDecimal getRecompensa() {
        return recompensa;
    }
}
