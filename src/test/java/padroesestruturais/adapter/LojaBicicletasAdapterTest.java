package padroesestruturais.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LojaBicicletasAdapterTest {

    @Test
    public void deveAprovarPagamentoUsandoSistemaAntigoAdaptado() {
        SistemaPagamentoAntigo sistemaAntigo = new SistemaPagamentoAntigo(5000.00);
        PagamentoLoja adapter = new SistemaPagamentoAntigoAdapter(sistemaAntigo);

        assertEquals(
                "Pagamento aprovado para João referente à bicicleta Mountain Bike Aro 29. " +
                        "Comprovante antigo gerado para João no valor de R$ 3000.0.",
                adapter.pagar("João", "Mountain Bike Aro 29", 3000.00)
        );
    }

    @Test
    public void deveRecusarPagamentoAcimaDoLimiteDoSistemaAntigo() {
        SistemaPagamentoAntigo sistemaAntigo = new SistemaPagamentoAntigo(5000.00);
        PagamentoLoja adapter = new SistemaPagamentoAntigoAdapter(sistemaAntigo);

        assertEquals(
                "Pagamento recusado para Maria referente à bicicleta Speed Bike Carbon.",
                adapter.pagar("Maria", "Speed Bike Carbon", 7000.00)
        );
    }

    @Test
    public void deveRealizarVendaComPagamentoAdaptado() {
        LojaBicicletas loja = criarLojaComAdapter();

        assertEquals(
                "Venda realizada. Pagamento aprovado para João referente à bicicleta Mountain Bike Aro 29. " +
                        "Comprovante antigo gerado para João no valor de R$ 3000.0.",
                loja.venderBicicleta("João", "Mountain Bike Aro 29", 3000.00)
        );

        assertEquals(1, loja.getEstoque().getQuantidade("Mountain Bike Aro 29"));
    }

    @Test
    public void naoDeveRealizarVendaComPagamentoRecusado() {
        LojaBicicletas loja = criarLojaComAdapter();

        assertEquals(
                "Venda não realizada. Pagamento recusado para Ana referente à bicicleta Speed Bike Carbon.",
                loja.venderBicicleta("Ana", "Speed Bike Carbon", 7000.00)
        );

        assertEquals(1, loja.getEstoque().getQuantidade("Speed Bike Carbon"));
    }

    @Test
    public void naoDeveRealizarVendaSemEstoque() {
        LojaBicicletas loja = criarLojaComAdapter();

        assertEquals(
                "Venda não realizada. Bicicleta indisponível: Gravel Bike.",
                loja.venderBicicleta("Carlos", "Gravel Bike", 4200.00)
        );
    }

    @Test
    public void deveManterReferenciaDoSistemaAntigoDentroDoAdapter() {
        SistemaPagamentoAntigo sistemaAntigo = new SistemaPagamentoAntigo(5000.00);
        SistemaPagamentoAntigoAdapter adapter = new SistemaPagamentoAntigoAdapter(sistemaAntigo);

        assertSame(sistemaAntigo, adapter.getSistemaPagamentoAntigo());
        assertEquals(5000.00, adapter.getSistemaPagamentoAntigo().getLimiteAprovacao());
    }

    private LojaBicicletas criarLojaComAdapter() {
        SistemaPagamentoAntigo sistemaAntigo = new SistemaPagamentoAntigo(5000.00);
        PagamentoLoja pagamentoAdaptado = new SistemaPagamentoAntigoAdapter(sistemaAntigo);

        LojaBicicletas loja = new LojaBicicletas(pagamentoAdaptado);
        loja.cadastrarBicicleta("Mountain Bike Aro 29", 2);
        loja.cadastrarBicicleta("Speed Bike Carbon", 1);

        return loja;
    }
}
