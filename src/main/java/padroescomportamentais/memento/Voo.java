package padroescomportamentais.memento;

import java.util.ArrayList;
import java.util.List;

public class Voo {

    private VooEstado estado;
    private List<VooEstado> memento = new ArrayList<VooEstado>();

    public VooEstado getEstado() {
        return this.estado;
    }

    public void setEstado(VooEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
    }

    public List<VooEstado> getEstados() {
        return this.memento;
    }
}
