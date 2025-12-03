package src.main.java.com.Ecommerce.Desconto;

public interface DescontoStrategy {
    double aplicar(double valorOriginal);
    String descricao();
}