public class Narrador extends Usuario {
    private String estiloNarracao;

    public Narrador(Integer id, String nome, String email, String estiloNarracao) {
        super(id, nome, email);
        this.estiloNarracao = estiloNarracao;
    }

    public void exibirInfo() {
        System.out.println("Narrador: " + getNome() + " | Estilo: " + estiloNarracao);
    }

    public void narrar() {
        System.out.println(getNome() + " está narrando uma obra.");
    }

    public String getEstiloNarracao() { return estiloNarracao; }
    public void setEstiloNarracao(String e) { this.estiloNarracao = e; }
}