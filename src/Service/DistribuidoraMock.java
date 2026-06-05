package Service;

import Model.Bebida;
import java.util.ArrayList;
import java.util.List;

public class DistribuidoraMock implements IDistribuidora {

    // Simula o banco de dados/estoque em memória
    private List<Bebida> bancoDeDadosBebidas = new ArrayList<>();

    @Override
    public void cadastrarBebida(Bebida bebida) {
        bancoDeDadosBebidas.add(bebida);
    }

    @Override
    public List<Bebida> listarBebidas() {
        return new ArrayList<>(bancoDeDadosBebidas); // Retorna uma cópia da lista
    }

    @Override
    public Bebida buscarBebidaPorCodigo(String codigo) {
        for (Bebida b : bancoDeDadosBebidas) {
            if (b.getCodigo().equalsIgnoreCase(codigo)) {
                return b;
            }
        }
        return null; // Retorna null se não encontrar
    }

    @Override
    public List<Bebida> buscarBebidasPorNome(String nome) {
        List<Bebida> resultado = new ArrayList<>();
        for (Bebida b : bancoDeDadosBebidas) {
            // Ignora maiúsculas/minúsculas para facilitar a busca
            if (b.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(b);
            }
        }
        return resultado;
    }

    @Override
    public List<Bebida> buscarBebidasPorTipo(boolean apenasAlcoolicas) {
        List<Bebida> resultado = new ArrayList<>();
        for (Bebida b : bancoDeDadosBebidas) {
            if (b.isAlcoolica() == apenasAlcoolicas) {
                resultado.add(b);
            }
        }
        return resultado;
    }
}