package src.main.java.com.Ecommerce.Pagamento;

public class Boleto implements FormaPagamento {
    public boolean processar(double valor) {
        System.out.println("\n Boleto gerado: R$ " + valor + " ");
        return true;
    }
    public String descricao() { return "Boleto Bancário"; }
}
