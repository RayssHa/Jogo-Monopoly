package models;

public class NegociacaoAceita implements RegraNegociacao{

    @Override
    public void aceitar(Negociacao negociacao) {
        throw new IllegalStateException("A negociação já foi aceita.");
    }

    @Override
    public void recusar(Negociacao negociacao) {
        throw new IllegalStateException("A negociação já foi aceita.");
    }

    @Override
    public void concluir(Negociacao negociacao) {
        negociacao.alterarEstado(new NegociacaoConcluida());
    }

    @Override
    public String getDescricao() {
        return "Aceita";
    }
}
