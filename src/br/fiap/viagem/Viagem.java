package br.fiap.viagem;

import br.fiap.carga.Carga;

public class Viagem {
    private double capacidade;
    private int index;
    private Carga [] cargas;
    private final int N = 20;

    public Viagem() {
        this.capacidade = 10000;
        this.cargas = new Carga[N];
        this.index = 0;
    }

    private boolean permitidoReservar (){
        if (index == 20){
            return false;
        }
        double auxTotal = 0;
        for (int i = 0; i < index; i++) {
            auxTotal += cargas[i].getPeso();
        }
        if (capacidade < auxTotal)
    }
}
