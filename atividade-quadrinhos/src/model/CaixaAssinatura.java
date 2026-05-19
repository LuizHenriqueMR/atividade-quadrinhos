package model;

import java.util.ArrayList;
import java.util.List;

public class CaixaAssinatura {

    private List<Item> itens;

    public CaixaAssinatura() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public double calcularTotal() {

        double total = 0;

        for (Item item : itens) {
            total += item.getValor();
        }

        return total;
    }

    public void mostrarCaixa() {

        System.out.println("\nItens da Caixa:");

        for (Item item : itens) {
            System.out.println("- " + item);
        }

        System.out.println("\nValor Total: R$ " + calcularTotal());
    }
}
