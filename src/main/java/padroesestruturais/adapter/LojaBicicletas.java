package padroesestruturais.adapter;

public class LojaBicicletas {

    private EstoqueBicicletas estoque;
    private PagamentoLoja pagamentoLoja;

    public LojaBicicletas(PagamentoLoja pagamentoLoja) {
        this.estoque = new EstoqueBicicletas();
        this.pagamentoLoja = pagamentoLoja;
    }

    public void cadastrarBicicleta(String modeloBicicleta, int quantidade) {
        estoque.adicionarBicicleta(modeloBicicleta, quantidade);
    }

    public String venderBicicleta(String cliente, String modeloBicicleta, double valor) {
        if (!estoque.possuiBicicleta(modeloBicicleta)) {
            return "Venda não realizada. Bicicleta indisponível: " + modeloBicicleta + ".";
        }

        String resultadoPagamento = pagamentoLoja.pagar(cliente, modeloBicicleta, valor);

        if (resultadoPagamento.startsWith("Pagamento aprovado")) {
            estoque.baixarEstoque(modeloBicicleta);
            return "Venda realizada. " + resultadoPagamento;
        }

        return "Venda não realizada. " + resultadoPagamento;
    }

    public EstoqueBicicletas getEstoque() {
        return estoque;
    }

    public PagamentoLoja getPagamentoLoja() {
        return pagamentoLoja;
    }
}
