public class Audiobook extends Conteudo {
    private Narrador autor;
    private String capitulos;

    public Audiobook(int id, String titulo, double duracao, Narrador autor, int capitulosNumero) {
        super(id, titulo, duracao);
        this.autor = autor;
        this.capitulos = "Capítulos: " + capitulosNumero;
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo audiobook: " + getTitulo() + " narrado por " + autor.getNome());
    }

    public void narrar() {
        System.out.println("Audiobook '" + getTitulo() + "' sendo narrado por " + autor.getNome());
    }

    public Narrador getAutor() { return autor; }
    public String getCapitulos() { return capitulos; }
}