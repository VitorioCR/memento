package padroescomportamentais.memento;

public class VooEstadoAtrasado implements VooEstado {

    private VooEstadoAtrasado() {};
    private static VooEstadoAtrasado instance = new VooEstadoAtrasado();
    public static VooEstadoAtrasado getInstance() {
        return instance;
    }
    
    public String getNomeEstado() {
        return "Atrasado";
    }
    
}
