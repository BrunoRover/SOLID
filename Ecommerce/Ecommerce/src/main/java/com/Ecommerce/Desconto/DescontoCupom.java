package src.main.java.com.Ecommerce.Desconto;

public class DescontoCupom implements DescontoStrategy {
    private final double percentual;
    private final String codigo;

    public DescontoCupom(String codigo, double percentual) {
        this.codigo = codigo;
        this.percentual = percentual;
    }

    public double aplicar(double valorOriginal) {
        return valorOriginal * (1 - percentual / 100);
    }
    public String descricao() { return "Cupom " + codigo + " (-" + percentual + "%)"; }
}
