public class Podcast extends Conteudo {
    private Apresentador apresentador;
    private int episodios;

    public Podcast(int id, String titulo, double duracao, Apresentador apresentador, int episodios) {
        super(id, titulo, duracao);
        this.apresentador = apresentador;
        this.episodios = episodios;
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo podcast: " + getTitulo() + " apresentado por " + apresentador.getNome());
    }

    public void ouvir() {
        reproduzir();
    }

    public Apresentador getApresentador() { return apresentador; }
    public int getEpisodios() { return episodios; }
}