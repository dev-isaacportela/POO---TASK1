package produto;

public class Eletronico extends Produto{
    private final String marca;
    
    public Eletronico(String SKU, String nome, double preco, String marca){
        super(nome, SKU, preco);
        this.marca = marca;
    }

    public String getMarca() { return marca; }
}
