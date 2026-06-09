package padroesestruturais.adapter;

public class SistemaPagamentoAntigo {

    private double limiteAprovacao;

    public SistemaPagamentoAntigo(double limiteAprovacao) {
        this.limiteAprovacao = limiteAprovacao;
    }

    public boolean autorizarPagamento(PagamentoAntigo pagamento) {
        return pagamento.getValorCompra() > 0
                && pagamento.getValorCompra() <= limiteAprovacao;
    }

    public String gerarComprovante(PagamentoAntigo pagamento) {
        return "Comprovante antigo gerado para "
                + pagamento.getNomeCliente()
                + " no valor de R$ "
                + pagamento.getValorCompra()
                + ".";
    }

    public double getLimiteAprovacao() {
        return limiteAprovacao;
    }
}
