package service;

import java.util.Random;

import model.CaixaAssinatura;
import model.Item;
import model.TipoPlano;

public class GeradorCaixa {

    private static final Item[] ITENS = {
            new Item("Quadrinhos", 15.0),
            new Item("Chaveiros", 5.0),
            new Item("Bustos", 10.0),
            new Item("Adesivos", 1.0),
            new Item("Posters", 25.0),
            new Item("Camisetas", 25.0),
            new Item("Canetas", 3.0),
            new Item("Miniaturas", 20.0)
    };

    public CaixaAssinatura gerarCaixa(TipoPlano plano) {

        CaixaAssinatura caixa = new CaixaAssinatura();

        Random random = new Random();

        for (int i = 0; i < plano.getQuantidadeItens(); i++) {

            int indice = random.nextInt(ITENS.length);

            caixa.adicionarItem(ITENS[indice]);
        }

        return caixa;
    }
}
