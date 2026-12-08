package models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Negociacao {

    private Jogador proponente;
    private Jogador destinatario;

    private BigDecimal dinheiroOferecido;
    private BigDecimal dinheiroSolicitado;

    private List<Propriedade> propriedadesOferecidas;
    private List<Propriedade> propriedadesSolicitadas;

    private RegraNegociacao estado;

    public Negociacao(Jogador proponente, Jogador destinatario,
                      BigDecimal dinheiroOferecido,
                      BigDecimal dinheiroSolicitado) {

        if (proponente == null || destinatario == null ||
                proponente == destinatario) {
            throw new IllegalArgumentException("Jogadores inválidos.");
        }

        this.proponente = proponente;
        this.destinatario = destinatario;
        this.dinheiroOferecido = dinheiroOferecido;
        this.dinheiroSolicitado = dinheiroSolicitado;

        this.propriedadesOferecidas = new ArrayList<>();
        this.propriedadesSolicitadas = new ArrayList<>();

        this.estado = new NegociacaoPendente();
    }

    public void adicionarPropriedadeOferecida(Propriedade propriedade) {
        if (propriedade.getProprietario() != proponente) {
            throw new IllegalArgumentException(
                    "O proponente não possui essa propriedade."
            );
        }

        propriedadesOferecidas.add(propriedade);
    }

    public void adicionarPropriedadeSolicitada(Propriedade propriedade) {
        if (propriedade.getProprietario() != destinatario) {
            throw new IllegalArgumentException(
                    "O destinatário não possui essa propriedade."
            );
        }

        propriedadesSolicitadas.add(propriedade);
    }

    public void aceitar() {
        estado.aceitar(this);
    }

    public void recusar() {
        estado.recusar(this);
    }

    public void concluir() {
        estado.concluir(this);
    }

    public void alterarEstado(RegraNegociacao novoEstado) {
        this.estado = novoEstado;
    }

    public Jogador getProponente() {
        return proponente;
    }

    public Jogador getDestinatario() {
        return destinatario;
    }

    public BigDecimal getDinheiroOferecido() {
        return dinheiroOferecido;
    }

    public BigDecimal getDinheiroSolicitado() {
        return dinheiroSolicitado;
    }

    public List<Propriedade> getPropriedadesOferecidas() {
        return Collections.unmodifiableList(propriedadesOferecidas);
    }

    public List<Propriedade> getPropriedadesSolicitadas() {
        return Collections.unmodifiableList(propriedadesSolicitadas);
    }

    public RegraNegociacao getEstado() {
        return estado;
    }
}
