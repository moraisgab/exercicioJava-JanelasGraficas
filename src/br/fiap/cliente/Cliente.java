package br.fiap.cliente;

public class Cliente {
    private int cnpj;
    private String nome;
    public Cliente(String nome, int cnpj) {
        this.nome = nome;
        this.cnpj = cnpj;
    }
    public int getCnpj() {
        return cnpj;
    }

    public String getNome() {
        return nome;
    }

    public String getDados(){
        return "\nCNPJ: " + cnpj + "\nNome: " + nome;
    }
}
