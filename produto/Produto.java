package produto;
import java.util.Objects;


/*
 * Classe base abstrata.
 * Abstrata pq n queremos instanciar produto diretamente.
 * Queremos suas especializações (Eletronico, Livro e etc) 
 */

public class Produto{

    /*
     * Atributos imutaveis (Não pode ser mudado depois)
     */
    private final String nome;
    private final String SKU;
    private final double preco;
    
    /*
     * Construtor: Obriga quem cria o produto informar os dados essenciais.
     */
    public Produto(String nome, String SKU, double preco){
        this.nome = nome;
        this.SKU = SKU;
        this.preco = preco;
    }

    // Gatters para acessar os tributos (encapisulamento).
    public String getNome() { return nome; }
    public String getSKU() { return SKU; }
    public double getPreco() { return preco; }

    /*
     * Usamos apenas os gatters e o hashcode para identificar produtos
     * sua SKU é unica.
     */
    @Override
    public boolean equals(Object o){
        //Se for o mesmo objeto em memoria já é igual.
        if(this == o) return true;
        //Se n for a mesma intancia de produto ela n pode ser igual.
        if(!(o instanceof Produto)) return false;
        // Dois produtos são iguais se tiverem o mesmo SKU.
        Produto p = (Produto) o;
        return Objects.equals(SKU, p.SKU);  
    }

    @Override
    public int hashCode(){
        return Objects.hash(SKU);
    }

    @Override
    public String toString(){
        return nome + " (SKU: " + SKU + ") - R$ " + preco;
    }

}