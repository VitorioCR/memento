package padroescomportamentais.memento;

public class VooEstadoCancelado implements VooEstado {

    private VooEstadoCancelado() {};
    private static VooEstadoCancelado instance = new VooEstadoCancelado();
    public static VooEstadoCancelado getInstance() {
        return instance;
    }
    
    public String getNomeEstado() {
        return "Cancelado";
    }
    
}
