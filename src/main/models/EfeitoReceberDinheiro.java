package models;

import java.math.BigDecimal;

public class EfeitoReceberDinheiro implements EfeitoCarta{

    private BigDecimal valor;

    public EfeitoReceberDinheiro(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }

        this.valor = valor;
    }

    @Override
    public void executar(Jogador jogador, ContextoCasa contexto) {
        if (jogador == null || contexto == null) {
            throw new IllegalArgumentException("Jogador e contexto são obrigatórios.");
        }

        contexto.receberRecompensa(jogador, valor);
    }


}
