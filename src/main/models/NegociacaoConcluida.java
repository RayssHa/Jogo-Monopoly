package models;

public class NegociacaoConcluida implements RegraNegociacao{

    @Override
    public void aceitar(Negociacao negociacao) {
        throw new IllegalStateException("Negociação já concluída.");
    }

    @Override
    public void recusar(Negociacao negociacao) {
        throw new IllegalStateException("Negociação já concluída.");
    }

    @Override
    public void concluir(Negociacao negociacao) {
        throw new IllegalStateException("Negociação já concluída.");
    }

    @Override
    public String getDescricao() {
        return "Concluída";
    }
}
