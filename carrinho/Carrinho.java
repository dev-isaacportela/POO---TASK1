package carrinho;
import produto.Produto;
import preco.PrecoPromocional;
import java.util.*;

public class Carrinho<T extends Produto> {
    // Armazena os itens adicionados
    private final List<T> itens = new ArrayList<>();

    /**
     * Adiciona um item do tipo T ao carrinho.
     */
    public void add(T item) { itens.add(item); }

    /**
     * Calcula o total do carrinho aplicando uma estratégia de preço (Strategy).
     * Assim, o mesmo carrinho pode usar DescontoPercentual, DescontoFixo, cupom, etc.
     */
    public double total(PrecoPromocional estrategia) {
        double total = 0;
        for (T item : itens) {
            total += estrategia.calcular(item); // polimorfismo: chama o "calcular" da estratégia passada
        }
        return total;
    }

    /**
     * Lista os itens no console. Usa o toString() de cada Produto para exibir.
     */
    public void listar() {
        itens.forEach(System.out::println);
    }
}
