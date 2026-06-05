package Controller;

import Model.*;
import Service.IDistribuidora;
import java.util.List;

// Primeiro Controller: Responsável por gerenciar novos cadastros
public class BebidaController {
    private IDistribuidora distribuidora;

    public BebidaController(IDistribuidora distribuidora) {
        this.distribuidora = distribuidora;
    }

    public void cadastrarCerveja(String codigo, String nome, double preco, double teor, String tipo) {
        Cerveja cerveja = new Cerveja(codigo, nome, preco, teor, tipo);
        distribuidora.cadastrarBebida(cerveja);
    }

    public void cadastrarRefrigerante(String codigo, String nome, double preco, boolean acucar, String sabor) {
        Refrigerante refrigerante = new Refrigerante(codigo, nome, preco, acucar, sabor);
        distribuidora.cadastrarBebida(refrigerante);
    }

    public List<Bebida> obterTodasBebidas() {
        return distribuidora.listarBebidas();
    }
}