package src.main.java.com.Ecommerce.Desconto;

public class SemDesconto implements DescontoStrategy {
    public double aplicar(double valorOriginal) { return valorOriginal; }
    public String descricao() { return "Sem desconto"; }
}
