public class Artista extends Usuario {
    private String generoMusical;

    public Artista(Integer id, String nome, String email, String generoMusical) {
        super(id, nome, email);
        this.generoMusical = generoMusical;
    }

    public void exibirInfo() {
        System.out.println("Artista: " + getNome() + " | Gênero: " + generoMusical);
    }

    public void publicarConteudo() {
        System.out.println(getNome() + " publicou um novo conteúdo!");
    }

    public String getGeneroMusical() { return generoMusical; }
    public void setGeneroMusical(String g) { this.generoMusical = g; }
}