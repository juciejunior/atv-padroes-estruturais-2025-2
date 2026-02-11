package br.edu.ifpb.padroes.atv2.restaurante.model;

public class ItemIndividual implements Item {
    private String nome;
    private double preco;

    public ItemIndividual (String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String getNome(){
        return nome;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public void exibir(String indentacao) {
        System.out.printf("%s- %s: R$ %.2f%n", indentacao, nome, preco);
    }
}
