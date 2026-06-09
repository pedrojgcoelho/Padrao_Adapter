package padroesestruturais.adapter;

public class SistemaPagamentoAntigoAdapter implements PagamentoLoja {

    private SistemaPagamentoAntigo sistemaPagamentoAntigo;

    public SistemaPagamentoAntigoAdapter(SistemaPagamentoAntigo sistemaPagamentoAntigo) {
        this.sistemaPagamentoAntigo = sistemaPagamentoAntigo;
    }

    @Override
    public String pagar(String cliente, String modeloBicicleta, double valor) {
        PagamentoAntigo pagamentoAntigo = new PagamentoAntigo(cliente, valor);

        if (sistemaPagamentoAntigo.autorizarPagamento(pagamentoAntigo)) {
            return "Pagamento aprovado para " + cliente
                    + " referente à bicicleta " + modeloBicicleta
                    + ". " + sistemaPagamentoAntigo.gerarComprovante(pagamentoAntigo);
        }

        return "Pagamento recusado para " + cliente
                + " referente à bicicleta " + modeloBicicleta + ".";
    }

    public SistemaPagamentoAntigo getSistemaPagamentoAntigo() {
        return sistemaPagamentoAntigo;
    }
}
