package services;

import models.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FalenciaService {

    private final Banco banco;

    public FalenciaService(Banco banco) {
        if (banco == null) {
            throw new IllegalArgumentException(
                    "O banco é obrigatório."
            );
        }

        this.banco = banco;
    }

    public boolean resolver(
            Divida divida,
            List<Propriedade> propriedadesParaVender
    ) {

        if (divida == null || propriedadesParaVender == null) {
            throw new IllegalArgumentException(
                    "A dívida e a lista de propriedades são obrigatórias."
            );
        }

        if (divida.estaQuitada()) {
            throw new IllegalStateException(
                    "Esta dívida já foi quitada."
            );
        }

        Jogador devedor = divida.getDevedor();

        // Primeiro verifica se o jogador já consegue pagar.
        if (devedor.getSaldo().compareTo(divida.getValor()) >= 0) {
            divida.quitar();
            return true;
        }

        // Valida todas as propriedades antes de realizar vendas.
        Set<Propriedade> propriedadesValidadas = new HashSet<>();

        for (Propriedade propriedade : propriedadesParaVender) {

            if (propriedade == null) {
                throw new IllegalArgumentException(
                        "A lista contém uma propriedade inválida."
                );
            }
            if (propriedade.getProprietario() != devedor) {
                throw new IllegalStateException(
                        "O jogador não possui todas as propriedades escolhidas."
                );
            }
            if (!propriedadesValidadas.add(propriedade)) {
                throw new IllegalArgumentException(
                        "Uma propriedade foi selecionada mais de uma vez."
                );
            }
        }

        // Vende somente o necessário para tentar quitar a dívida.
        for (Propriedade propriedade : propriedadesParaVender) {

            if (devedor.getSaldo().compareTo(divida.getValor()) >= 0) {
                break;
            }
            banco.recomprarPropriedade(devedor, propriedade);
        }

        // Verifica novamente o saldo.
        if (devedor.getSaldo().compareTo(divida.getValor()) >= 0) {
            divida.quitar();
            return true;
        }
        // Não conseguiu levantar dinheiro suficiente.
        devedor.alterarEstado(new EstadoFalido());

        return false;
    }
}
