package padroescomportamentais.memento;

public class VooEstadoEmbarcando implements VooEstado {

    private VooEstadoEmbarcando() {};
    private static VooEstadoEmbarcando instance = new VooEstadoEmbarcando();
    public static VooEstadoEmbarcando getInstance() {
        return instance;
    }
    
    public String getNomeEstado() {
        return "Embarcando";
    }
    
}
