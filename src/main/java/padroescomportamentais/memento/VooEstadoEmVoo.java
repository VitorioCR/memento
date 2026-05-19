package padroescomportamentais.memento;

public class VooEstadoEmVoo implements VooEstado {

    private VooEstadoEmVoo() {};
    private static VooEstadoEmVoo instance = new VooEstadoEmVoo();
    public static VooEstadoEmVoo getInstance() {
        return instance;
    }
    
    public String getNomeEstado() {
        return "Em Voo";
    }
    
}
