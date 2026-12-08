package models;

import java.math.BigDecimal;

public class AluguelComum implements RegraAluguel{
    @Override
    public BigDecimal calcularAluguel(Propriedade propriedade) {
        BigDecimal aluguel = propriedade.getValorAluguel();
        for (Construcao construcao : propriedade.getConstrucoes()) {
            aluguel = aluguel.add(construcao.getAdicionalAluguel());
        }
        return aluguel;
    }
}
