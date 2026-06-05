package Controller;

import Model.Bebida;
import Service.IDistribuidora;
import java.util.List;

// Segundo Controller: Responsável exclusivo pelas buscas e consultas
public class ConsultaBebidaController {
    private IDistribuidora distribuidora;

    public ConsultaBebidaController(IDistribuidora distribuidora) {
        this.distribuidora = distribuidora;
    }

    public Bebida buscarPorCodigo(String codigo) {
        return distribuidora.buscarBebidaPorCodigo(codigo);
    }

    public List<Bebida> buscarPorNome(String nome) {
        return distribuidora.buscarBebidasPorNome(nome);
    }

    public List<Bebida> buscarPorTipo(boolean isAlcoolica) {
        return distribuidora.buscarBebidasPorTipo(isAlcoolica);
    }
}