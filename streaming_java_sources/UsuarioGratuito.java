public class UsuarioGratuito extends Usuario {
    private boolean anuncio;

    public UsuarioGratuito(Integer id, String nome, String email, boolean anuncio) {
        super(id, nome, email);
        this.anuncio = anuncio;
    }

    public void exibirInfo() {
        System.out.println("UsuarioGratuito: " + getNome() + " | Anúncios: " + (anuncio ? "Ativos" : "Desativados"));
    }

    public void ouvirAnuncio() {
        System.out.println(getNome() + " está ouvindo um anúncio...");
    }

    public boolean isAnuncio() { return anuncio; }
    public void setAnuncio(boolean a) { this.anuncio = a; }
}