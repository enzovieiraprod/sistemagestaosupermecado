public class Main {

    public static void main(String[] args) {

        Fornecedor fornecedor1 = new Fornecedor("Carrefour", "111111", "Brasil");
        Fornecedor fornecedor2 = new Fornecedor("Apple", "222222", "Estados Unidos");

        ProdutoAlimenticio alimento = new ProdutoAlimenticio(
                "Sucrilhos", 1001, 15.0, fornecedor1, 3);

        ProdutoEletronico eletronico = new ProdutoEletronico(
                "Macbook air m1", 2001, 5000.0, fornecedor2, 4);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        carrinho.adicionarItem(alimento);
        carrinho.adicionarItem(eletronico);
        
        carrinho.processarCompra();
    }
}