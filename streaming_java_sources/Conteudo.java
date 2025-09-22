public abstract class Conteudo {
    private int id;
    private String titulo;
    private double duracao; // em minutos ou segundos conforme decidir

    public Conteudo(int id, String titulo, double duracao) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
    }

    public abstract void reproduzir();

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public double getDuracao() { return duracao; }
    public void setId(int id) { this.id = id; }
    public void setTitulo(String t) { this.titulo = t; }
    public void setDuracao(double d) { this.duracao = d; }
}