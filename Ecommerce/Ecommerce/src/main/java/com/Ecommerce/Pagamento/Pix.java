package src.main.java.com.Ecommerce.Pagamento;

public class Pix implements FormaPagamento {
    public boolean processar(double valor) {
        System.out.println("QR Code PIX gerado: R$ " + valor);
        System.out.println("Aguardando pagamento...");
        return true;
    }
    public String descricao() { return "PIX"; }
}