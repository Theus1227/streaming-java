public class UsuarioFamilia extends Usuario {
    private int numeroMembros;

    public UsuarioFamilia(Integer id, String nome, String email, int numeroMembros) {
        super(id, nome, email);
        this.numeroMembros = numeroMembros;
    }

    public void exibirInfo() {
        System.out.println("UsuarioFamilia: " + getNome() + " | Nº membros: " + numeroMembros);
    }

    public void adicionarMembro() {
        numeroMembros++;
        System.out.println("Membro adicionado. Total: " + numeroMembros);
    }

    public int getNumeroMembros() { return numeroMembros; }
    public void setNumeroMembros(int n) { this.numeroMembros = n; }
}