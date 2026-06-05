package Model;

// 5. Classe Concreta: Refrigerante
public class Refrigerante extends BebidaNaoAlcoolica {
    private String sabor;

    public Refrigerante(String codigo, String nome, double preco, boolean contemAcucar, String sabor) {
        super(codigo, nome, preco, contemAcucar);
        this.sabor = sabor;
    }

    public String getSabor() { return sabor; }
    public void setSabor(String sabor) { this.sabor = sabor; }

    @Override
    public String getDescricaoBebida() {
        String acucar = isContemAcucar() ? "Com Açúcar" : "Zero Açúcar";
        return String.format("[Refrigerante de %s] %s | Cod: %s | Preço: R$%.2f | %s",
                sabor, getNome(), getCodigo(), getPreco(), acucar);
    }
}