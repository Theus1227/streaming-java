public class UsuarioPremium extends Usuario {
    private double valorMensal;

    public UsuarioPremium(Integer id, String nome, String email, double valorMensal) {
        super(id, nome, email);
        this.valorMensal = valorMensal;
    }

    public void exibirInfo() {
        System.out.println("UsuarioPremium: " + getNome() + " | Valor Mensal: R$ " + valorMensal);
    }

    public void baixar(String conteudo) {
        System.out.println(getNome() + " baixou: " + conteudo);
    }

    public double getValorMensal() { return valorMensal; }
    public void setValorMensal(double v) { this.valorMensal = v; }
}