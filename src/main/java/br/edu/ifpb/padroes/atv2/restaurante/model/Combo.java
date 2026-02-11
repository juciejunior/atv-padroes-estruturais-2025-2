package br.edu.ifpb.padroes.atv2.restaurante.model;

import java.util.ArrayList;
import java.util.List;

public class Combo implements Item {
    private String nome;
    private List<Item> itens = new ArrayList<>();
    private double desconto;

    public Combo(String nome, double desconto){
        this.nome = nome;
        this.desconto = desconto;
    }

    public void adicionarItem(Item item){
        itens.add(item);
    }

    public void removerItem(Item item){
        itens.remove(item);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        double total = 0;

        for(Item item : itens){
            total += item.getPreco();
        }

        return total * (1 - desconto);
    }

    @Override
    public void exibir(String indentacao) {
        System.out.printf("%s+ %s (Combo): R$ %.2f%n", indentacao, nome, getPreco());

        for (Item item : itens) {
            item.exibir(indentacao + "   ");
        }

    }
}
