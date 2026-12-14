public class Carro extends Bem {

    private String placa;
    private double quilometragemAtual;

    public Carro(Long id, String nome,
                 String placa, double quilometragemAtual) {

        super(id, nome);
        this.placa = placa;
        this.quilometragemAtual = quilometragemAtual;
    }

    public String getPlaca() {
        return placa;
    }

    public double getQuilometragemAtual() {
        return quilometragemAtual;
    }

    public void atualizarQuilometragem(double km) {
        this.quilometragemAtual = km;
    }
}