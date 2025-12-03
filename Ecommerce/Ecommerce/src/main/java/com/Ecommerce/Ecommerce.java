package src.main.java.com.Ecommerce;

import src.main.java.com.Ecommerce.Desconto.*;
import src.main.java.com.Ecommerce.Model.*;
import src.main.java.com.Ecommerce.Notificacao.*;
import src.main.java.com.Ecommerce.Pagamento.*;
import src.main.java.com.Ecommerce.Service.*;

public class Ecommerce {
    public static void main(String[] args) {
        System.out.println("E-COMMERCE\n");

        Carrinho carrinho = new Carrinho();
        carrinho.adicionar(new Produto("MacBook", 8500.00), 1);
        carrinho.adicionar(new Produto("Mouse", 459.90), 1);
        carrinho.adicionar(new Produto("Fone", 1890.00), 1);

        CheckoutService checkout1 = new CheckoutService(
            new DescontoCupom("BLACK", 20), 
            new Pix(), 
            new EmailNotificador()
        );
        checkout1.finalizar(carrinho, "teste@teste.com");

        CheckoutService checkout2 = new CheckoutService(
            new DescontoPrimeiraCompra(),
            new Boleto(),
            new SmsNotificador()
        );
        checkout2.finalizar(carrinho, "99999999999");

        CheckoutService checkout3 = new CheckoutService(
            new SemDesconto(),
            new CartaoCredito(),
            new EmailNotificador()
        );
        checkout3.finalizar(carrinho, "cliente@cliente.com");
    }
}
