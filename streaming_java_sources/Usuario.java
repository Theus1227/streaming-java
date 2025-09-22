public class Usuario {
    private Integer id;
    private String nome;
    private String email;

    public Usuario(Integer id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public void fazerLogin() {
        System.out.println(nome + " realizou login.");
    }

    public void ouvirConteudo(Conteudo c) {
        System.out.println(nome + " está ouvindo: " + c.getTitulo());
    }

    public void exibirInfo() {
        System.out.println("Usuario{id=" + id + ", nome='" + nome + "', email='" + email + "'}");
    }

    // getters & setters
    public Integer getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public void setId(Integer id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
}