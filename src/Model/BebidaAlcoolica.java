package Model;

// 2. Classe Abstrata para Bebidas Alcoólicas
public abstract class BebidaAlcoolica extends Bebida {
    private double teorAlcoolico;

    public BebidaAlcoolica(String codigo, String nome, double preco, double teorAlcoolico) {
        super(codigo, nome, preco);
        this.teorAlcoolico = teorAlcoolico;
    }

    public double getTeorAlcoolico() { return teorAlcoolico; }
    public void setTeorAlcoolico(double teorAlcoolico) { this.teorAlcoolico = teorAlcoolico; }

    @Override
    public boolean isAlcoolica() { return true; }
}