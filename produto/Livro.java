package produto;

public class Livro extends Produto {
    private final String autor;
    
    public Livro(String SKU, String nome, double preco, String autor){
        super(SKU, nome, preco);
        this.autor = autor;
    }

    public String getAutor() { return autor; }
}
