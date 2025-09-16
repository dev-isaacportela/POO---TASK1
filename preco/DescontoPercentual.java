package preco;
import produto.Produto;

public class DescontoPercentual implements PrecoPromocional {
    private final double percentual; // ex.: 10 para 10%

    public DescontoPercentual(double percentual) {
        this.percentual = percentual;
    }

    @Override
    public double calcular(Produto p) {
        // Fecha a conta: preço * (1 - percentual/100)
        return p.getPreco() * (1 - percentual / 100.0);
    }
}
