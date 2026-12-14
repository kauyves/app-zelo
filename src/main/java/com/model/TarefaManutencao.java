import com.enums.TipoPeriodicidade;

public class TarefaManutencao {
    private String descricao;
    private TipoPeriodicidade tipoPeriodicidade;

    private int intervaloMeses;
    private double intervaloKm;

    private LocalDate proximaData;
    private Double proximaQuilometragem;
}