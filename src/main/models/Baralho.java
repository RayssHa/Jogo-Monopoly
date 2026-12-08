package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {

    private List<Carta> cartas;

    public Baralho(List<Carta> cartas) {
        if (cartas == null || cartas.isEmpty()) {
            throw new IllegalArgumentException("O baralho não pode estar vazio.");
        }

        this.cartas = new ArrayList<>(cartas);
        embaralhar();
    }

    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    public Carta comprarCarta() {
        if (cartas.isEmpty()) {
            throw new IllegalStateException("Não existem cartas disponíveis.");
        }

        Carta carta = cartas.remove(0);
        cartas.add(carta);

        return carta;
    }

    public int getQuantidadeCartas() {
        return cartas.size();
    }
}
