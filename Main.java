// Importações das classes dos diferentes pacotes
import carrinho.Carrinho;            // Produto, Livro, Eletronico
import preco.*;              // PrecoPromocional, DescontoPercentual, DescontoFixo
import produto.*;    // Carrinho

/**
 * Classe principal para executar o exemplo de POO.
 * Mostra herança, interface (Strategy), composição e polimorfismo em ação.
 */
public class Main {
    public static void main(String[] args) {
        // Cria um carrinho que aceita qualquer Produto (Livro, Eletronico, etc.)
        Carrinho<Produto> c = new Carrinho<>();

        // Adiciona um Livro e um Eletronico (herança de Produto)
        c.add(new Livro("L1","Clean Code",120.0,"Robert C. Martin"));
        c.add(new Eletronico("E1","Fone Bluetooth",200.0,"Sony"));

        // Mostra os itens (imprime via toString() de Produto)
        System.out.println("Itens no carrinho:");
        c.listar();

        // Define duas estratégias de preço (padrão Strategy)
        PrecoPromocional desconto10 = new DescontoPercentual(10); // 10% off
        PrecoPromocional desconto50reais = new DescontoFixo(50);  // R$50 off

        // Aplica as estratégias no mesmo carrinho, sem alterar as classes de produto
        System.out.println("\nTotal com 10% de desconto: R$ " + c.total(desconto10));
        System.out.println("Total com desconto fixo de R$50: R$ " + c.total(desconto50reais));
    }
}
