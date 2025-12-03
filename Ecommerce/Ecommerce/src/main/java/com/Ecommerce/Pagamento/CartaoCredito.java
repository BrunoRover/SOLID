package src.main.java.com.Ecommerce.Pagamento;

public class CartaoCredito implements FormaPagamento {
    public boolean processar(double valor) {
        System.out.println("Pagamento de R$ " + valor);
        return true;
    }
    public String descricao() { return "Cartão de Credito"; }
}

