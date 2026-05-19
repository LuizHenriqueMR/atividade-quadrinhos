package model;

public enum TipoPlano {

    BRONZE(3),
    PRATA(5),
    OURO(7),
    PLATINA(10);

    private int quantidadeItens;

    TipoPlano(int quantidadeItens) {
        this.quantidadeItens = quantidadeItens;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }
}
