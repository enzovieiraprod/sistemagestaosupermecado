public class ProdutoAlimenticio extends Produto {

    private int diasValidade;

    //Construtor
    public ProdutoAlimenticio(String nome, int codigoBarras, double precoBase, Fornecedor fornecedor, int diasValidade) {
        super(nome, codigoBarras, precoBase, fornecedor);
        this.diasValidade = diasValidade;
    }

    @Override
    public double calcularPrecoFinal() {

        double precoFinal = getPrecoBase() * 1.20;

        if (diasValidade <= 5) {
            precoFinal = precoFinal * 0.70;
        }
        return precoFinal;
    }
}