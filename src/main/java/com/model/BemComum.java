public class BemComum extends Bem {

    private String local;

    public BemComum(Long id, String nome, String local) {
        super(id, nome);
        this.local = local;
    }

    public String getLocal() {
        return local;
    }
}