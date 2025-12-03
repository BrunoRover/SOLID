package src.main.java.com.Ecommerce.Model;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private final List<ItemCarrinho> itens = new ArrayList<>();

    public void adicionar(Produto produto, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        itens.add(new ItemCarrinho(produto, quantidade));
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public double subtotal() {
        return itens.stream().mapToDouble(ItemCarrinho::subtotal).sum();
    }

    public void exibirCarrinho() {
        System.out.println("Itens no carrinho:");
        for (ItemCarrinho item : itens) {
            System.out.println("  " + item);
        }
        System.out.printf("  Subtotal: R$ %.2f%n%n", subtotal());
    }
}
