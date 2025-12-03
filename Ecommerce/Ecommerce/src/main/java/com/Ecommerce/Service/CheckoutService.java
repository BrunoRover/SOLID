package src.main.java.com.Ecommerce.Service;

import src.main.java.com.Ecommerce.Desconto.DescontoStrategy;
import src.main.java.com.Ecommerce.Model.Carrinho;
import src.main.java.com.Ecommerce.Notificacao.Notificador;
import src.main.java.com.Ecommerce.Pagamento.FormaPagamento;

public class CheckoutService {
    private final DescontoStrategy desconto; // depende da abstracao
    private final FormaPagamento pagamento;
    private final Notificador notificador;

    // injecao de dependencia
    public CheckoutService(DescontoStrategy desconto, FormaPagamento pagamento, Notificador notificador) {
        this.desconto = desconto;
        this.pagamento = pagamento;
        this.notificador = notificador;
    }

    public boolean finalizar(Carrinho carrinho, String clienteDestino) {
        carrinho.exibirCarrinho();

        double valorOriginal = carrinho.subtotal();
        double valorFinal = desconto.aplicar(valorOriginal);

        System.out.println("Desconto: " + desconto.descricao());
        if (valorOriginal > valorFinal) {
            System.out.printf("Valor com original: R$ " + valorOriginal + " Valor com desconto: " + valorFinal);
        }

        boolean sucesso = pagamento.processar(valorFinal);

        if (sucesso) {
            String msg = "Seu pedido de R$ " + valorFinal + " foi confirmado ";
            notificador.enviar(clienteDestino, msg);
            System.out.println("Pedido finalizado\n" + "\n");
        }
        return sucesso;
    }
}
