package preco;
import produto.Produto;

public interface PrecoPromocional {
    /**
     * @param p Produto cujo preço queremos calcular
     * @return preço final (já com a promoção/estratégia aplicada)
     */
    double calcular(Produto p);
}