package br.edu.ifpb.padroes.atv2.restaurante.model;

public interface Item {
    String getNome();
    double getPreco();
    void exibir(String indentacao);
}
