public class Apresentador extends Usuario {
    private String programa;

    public Apresentador(Integer id, String nome, String email, String programa) {
        super(id, nome, email);
        this.programa = programa;
    }

    public void exibirInfo() {
        System.out.println("Apresentador: " + getNome() + " | Programa: " + programa);
    }

    public void apresentar() {
        System.out.println(getNome() + " está apresentando o programa: " + programa);
    }

    public String getPrograma() { return programa; }
    public void setPrograma(String p) { this.programa = p; }
}