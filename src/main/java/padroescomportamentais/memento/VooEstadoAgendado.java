package padroescomportamentais.memento;

public class VooEstadoAgendado implements VooEstado {

    private VooEstadoAgendado() {};
    private static VooEstadoAgendado instance = new VooEstadoAgendado();
    public static VooEstadoAgendado getInstance() {
        return instance;
    }
    
    public String getNomeEstado() {
        return "Agendado";
    }
    
}
