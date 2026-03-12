import java.util.ArrayList;

public class CarrinhoDeCompras {

    private ArrayList<Produto> itens;

    //Construtor
    public CarrinhoDeCompras() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto) {
        itens.add(produto);
    }

    public void processarCompra() {

        double total = 0;

        for (Produto produto : itens) {
            double precoFinal = produto.calcularPrecoFinal();
            total += precoFinal;

            System.out.println("Nome do produto: " + produto.getNome());
            System.out.println("Preço final: " + precoFinal);
        }

        System.out.println("Total da compra: " + total);
    }
}