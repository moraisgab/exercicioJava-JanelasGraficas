package br.fiap.carga;
import br.fiap.cliente.Cliente;

import java.util.Random;

public class Carga {
    private int id;
    private String destino;
    private double peso;
    private Cliente cliente;

    public Carga(String destino, Cliente cliente) {
        this.destino = destino;
        this.cliente = cliente;
        this.id = gerarId();
        this.peso = gerarPeso();
    }

    private int gerarId(){
        Random rd = new Random();
        return rd.nextInt(1000,9999);
    }
    private double gerarPeso(){
        Random rd = new Random();
        return rd.nextDouble(100,500);
    }

    public int getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getDados(){
        return "\nID: " + id + "\n Cliente: " + cliente + "\n Destino: " +
                destino + "\nPeso: " + peso;
    }
}
