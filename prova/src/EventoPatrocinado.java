import java.util.ArrayList;
import java.util.List;

public class EventoPatrocinado extends Evento{
    private String nomePatrocinador;
    private float valor;

    public EventoPatrocinado(String descricao, String dataInicio, String dataFim, ArrayList<Palestra> palestras, String nomePatrocinador, float valor) {
        super(descricao, dataInicio, dataFim, palestras);
        this.nomePatrocinador = nomePatrocinador;
        this.valor = valor;
    }

    public String getNomePatrocinador() {
        return nomePatrocinador;
    }

    public void setNomePatrocinador(String nomePatrocinador) {
        this.nomePatrocinador = nomePatrocinador;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "EventoPatrocinado{" +
                "nomePatrocinador='" + nomePatrocinador + '\'' +
                ", valor=" + valor +
                '}';
    }
}
