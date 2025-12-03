package src.main.java.com.Ecommerce.Desconto;

public class DescontoPrimeiraCompra implements DescontoStrategy {
    public double aplicar(double valorOriginal) { return valorOriginal * 0.85; } 
    public String descricao() { return "Primeira compra -15%"; }
}