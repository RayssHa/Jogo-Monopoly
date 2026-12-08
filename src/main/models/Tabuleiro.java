package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tabuleiro {

    private List<Casa> casas;

    public Tabuleiro() {
        this.casas = new ArrayList<>();
    }

    //adicionar casas no tabuleiro e obter a casa atraves da posição
    public void adicionarCasa(Casa casa) {
        if (casa == null) {
            throw new IllegalArgumentException("Casa inválida.");
        }
        if (casa.getPosicao() != casas.size()) {
            throw new IllegalArgumentException(
                    "A posição da casa deve corresponder à próxima posição do tabuleiro."
            );
        }
        casas.add(casa);
    }

    public Casa obterCasa(int posicao) {
        if (posicao < 0 || posicao >= casas.size()) {
            throw new IndexOutOfBoundsException("Posição inválida.");
        }
        return casas.get(posicao);
    }
    public int quantidadeCasas() {
        return casas.size();
    }

    public List<Casa> getCasas() {
        return Collections.unmodifiableList(casas);
    }
}
