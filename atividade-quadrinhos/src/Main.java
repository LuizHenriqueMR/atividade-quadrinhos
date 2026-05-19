import model.CaixaAssinatura;
import model.TipoPlano;
import service.GeradorCaixa;

public class Main {

    public static void main(String[] args) {

        GeradorCaixa gerador = new GeradorCaixa();

        System.out.println("=== CAIXA BRONZE ===");
        CaixaAssinatura bronze = gerador.gerarCaixa(TipoPlano.BRONZE);
        bronze.mostrarCaixa();

        System.out.println("\n============================");

        System.out.println("=== CAIXA PRATA ===");
        CaixaAssinatura prata = gerador.gerarCaixa(TipoPlano.PRATA);
        prata.mostrarCaixa();

        System.out.println("\n============================");

        System.out.println("=== CAIXA OURO ===");
        CaixaAssinatura ouro = gerador.gerarCaixa(TipoPlano.OURO);
        ouro.mostrarCaixa();

        System.out.println("\n============================");

        System.out.println("=== CAIXA PLATINA ===");
        CaixaAssinatura platina = gerador.gerarCaixa(TipoPlano.PLATINA);
        platina.mostrarCaixa();
    }
}
