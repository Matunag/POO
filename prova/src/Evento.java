import java.util.ArrayList;
import java.util.List;

public class Evento {
    private String descricao;
    private String dataInicio;
    private String dataFim;
    private ArrayList<Palestra> palestras;

    public Evento(String descricao, String dataInicio, String dataFim, ArrayList<Palestra> palestras) {
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.palestras = palestras;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public ArrayList<Palestra> getPalestras() {
        return palestras;
    }

    public void setPalestras(ArrayList<Palestra> palestras) {
        this.palestras = palestras;
    }

    public void addPalestra(Palestra p){
        this.palestras.add(p);
    }

    @Override
    public String toString() {
        return "Evento{" +
                "descricao='" + descricao + '\'' +
                ", dataInicio='" + dataInicio + '\'' +
                ", dataFim='" + dataFim + '\'' +
                ", palestras=" + palestras +
                '}';
    }
}
