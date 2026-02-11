package br.edu.ifpb.padroes.atv2.restaurante;

import br.edu.ifpb.padroes.atv2.restaurante.model.Combo;
import br.edu.ifpb.padroes.atv2.restaurante.model.Item;
import br.edu.ifpb.padroes.atv2.restaurante.model.ItemIndividual;

public class Main {
    public static void main(String[] args){

        Item hamb = new ItemIndividual("Hambúrguer", 25);
        Item refri = new ItemIndividual("Refrigerante", 8);
        Item batata = new ItemIndividual("Batata Frita", 12);
        Item sobremesa = new ItemIndividual("Sorvete", 10);

        Combo comboLanche = new Combo("Combo Lanche", 0.10);
        comboLanche.adicionarItem(hamb);
        comboLanche.adicionarItem(refri);
        comboLanche.adicionarItem(batata);

        Combo comboFamilia = new Combo("Combo Família", 0.15);
        comboFamilia.adicionarItem(comboLanche);
        comboFamilia.adicionarItem(sobremesa);

        comboFamilia.exibir("");

        System.out.printf("%nTotal final: R$ %.2f%n", comboFamilia.getPreco());

    }
}
