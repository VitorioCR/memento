package padroescomportamentais.memento;

public class VooEstadoAterrissado implements VooEstado {

    private VooEstadoAterrissado() {};
    private static VooEstadoAterrissado instance = new VooEstadoAterrissado();
    public static VooEstadoAterrissado getInstance() {
        return instance;
    }
    
    public String getNomeEstado() {
        return "Aterrissado";
    }
    
}
