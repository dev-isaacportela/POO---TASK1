package preco;
import produto.Produto;

public class DescontoFixo implements PrecoPromocional {
    private final double valor; // ex.: 50.0 para abater R$50

    public DescontoFixo(double valor) {
        this.valor = valor;
    }

    @Override
    public double calcular(Produto p) {
        // Garante que o preço não fique negativo
        return Math.max(0, p.getPreco() - valor);
    }
}
