package Service;

import Model.Bebida;
import java.util.List;

public interface IDistribuidora {
    // Métodos esperados pelo Aluno 1
    void cadastrarBebida(Bebida bebida);
    List<Bebida> listarBebidas();
    Bebida buscarBebidaPorCodigo(String codigo);
    List<Bebida> buscarBebidasPorNome(String nome);
    List<Bebida> buscarBebidasPorTipo(boolean apenasAlcoolicas);
}