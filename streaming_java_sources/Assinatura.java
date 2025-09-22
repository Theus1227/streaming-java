public class Assinatura {
    private String tipo;
    private double preco;

    public Assinatura() {}

    public Assinatura(String tipo, double preco) {
        this.tipo = tipo;
        this.preco = preco;
    }

    public void renovar() {
        System.out.println("Assinatura " + tipo + " renovada. Valor: R$ " + preco);
    }

    public void exibir() {
        System.out.println("Assinatura{tipo='" + tipo + "', preco=R$ " + preco + "}");
    }

    public String getTipo() { return tipo; }
    public double getPreco() { return preco; }
    public void setTipo(String t) { this.tipo = t; }
    public void setPreco(double p) { this.preco = p; }
}