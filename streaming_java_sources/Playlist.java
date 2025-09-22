import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String nome;
    private Usuario dono;
    private List<Conteudo> conteudos;

    public Playlist(String nome, Usuario dono) {
        this.nome = nome;
        this.dono = dono;
        this.conteudos = new ArrayList<>();
    }

    public void addConteudo(Conteudo c) {
        conteudos.add(c);
        System.out.println("Conteúdo '" + c.getTitulo() + "' adicionado à playlist '" + nome + "'");
    }

    public void reproduzir() {
        System.out.println("Reproduzindo playlist: " + nome);
        for (Conteudo c : conteudos) {
            c.reproduzir();
        }
    }

    public void exibirInfo() {
        System.out.println("Playlist{nome='" + nome + "', dono=" + dono.getNome() + ", itens=" + conteudos.size() + "}");
    }
}