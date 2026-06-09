package padroesestruturais.adapter;

public class LojaBicicletasAdapterDemo {

    public static void main(String[] args) {
        SistemaPagamentoAntigo sistemaAntigo = new SistemaPagamentoAntigo(5000.00);
        PagamentoLoja pagamentoAdaptado = new SistemaPagamentoAntigoAdapter(sistemaAntigo);

        LojaBicicletas loja = new LojaBicicletas(pagamentoAdaptado);

        loja.cadastrarBicicleta("Mountain Bike Aro 29", 2);
        loja.cadastrarBicicleta("Speed Bike Carbon", 1);

        System.out.println(loja.venderBicicleta("João", "Mountain Bike Aro 29", 3000.00));
        System.out.println(loja.venderBicicleta("Maria", "Speed Bike Carbon", 7000.00));
        System.out.println(loja.venderBicicleta("Carlos", "Gravel Bike", 4200.00));
    }
}
