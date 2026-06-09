package padroesestruturais.adapter;

public class PagamentoAntigo {

    private String nomeCliente;
    private double valorCompra;

    public PagamentoAntigo(String nomeCliente, double valorCompra) {
        this.nomeCliente = nomeCliente;
        this.valorCompra = valorCompra;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public double getValorCompra() {
        return valorCompra;
    }
}
