package src.main.java.com.Ecommerce.Pagamento;

public interface FormaPagamento {
    boolean processar(double valor);
    String descricao();
}
