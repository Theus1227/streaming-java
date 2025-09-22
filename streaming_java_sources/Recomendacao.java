public class Recomendacao {
    private String criterio;

    public Recomendacao(String criterio) {
        this.criterio = criterio;
    }

    public void sugerir() {
        System.out.println("Recomendação gerada: " + criterio);
    }

    public String getCriterio() { return criterio; }
    public void setCriterio(String c) { this.criterio = c; }
}