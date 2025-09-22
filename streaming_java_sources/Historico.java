import java.util.ArrayList;
import java.util.List;

public class Historico {
    private String conteudo;
    private List<String> entradas;

    public Historico(String conteudo) {
        this.conteudo = conteudo;
        this.entradas = new ArrayList<>();
    }

    public void adicionarEntrada(String e) {
        entradas.add(e);
    }

    public void exibir() {
        System.out.println("Historico: " + conteudo);
        for (String e : entradas) {
            System.out.println(" - " + e);
        }
    }

    public String getConteudo() { return conteudo; }
}