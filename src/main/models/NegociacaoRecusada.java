package models;

public class NegociacaoRecusada implements RegraNegociacao{

    @Override
    public void aceitar(Negociacao negociacao) {
        throw new IllegalStateException("A negociação foi recusada.");
    }

    @Override
    public void recusar(Negociacao negociacao) {
        throw new IllegalStateException("A negociação já foi recusada.");
    }

    @Override
    public void concluir(Negociacao negociacao) {
        throw new IllegalStateException("Negociação recusada não pode ser concluída.");
    }

    @Override
    public String getDescricao() {
        return "Recusada";
    }
}
