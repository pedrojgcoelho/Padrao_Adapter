package padroesestruturais.adapter;

import java.util.HashMap;
import java.util.Map;

public class EstoqueBicicletas {

    private Map<String, Integer> bicicletas;

    public EstoqueBicicletas() {
        this.bicicletas = new HashMap<>();
    }

    public void adicionarBicicleta(String modeloBicicleta, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        bicicletas.put(modeloBicicleta, getQuantidade(modeloBicicleta) + quantidade);
    }

    public boolean possuiBicicleta(String modeloBicicleta) {
        return getQuantidade(modeloBicicleta) > 0;
    }

    public void baixarEstoque(String modeloBicicleta) {
        if (!possuiBicicleta(modeloBicicleta)) {
            throw new IllegalStateException("Bicicleta indisponível no estoque.");
        }

        bicicletas.put(modeloBicicleta, getQuantidade(modeloBicicleta) - 1);
    }

    public int getQuantidade(String modeloBicicleta) {
        return bicicletas.getOrDefault(modeloBicicleta, 0);
    }
}
