
package Model;

/**
 *
 * @author gleisy
 */
public class Reserva {
    private String destino;
    private String código;

    public Reserva(String destino, String código) {
        this.destino = destino;
        this.código = código;
    }

    public String getCodigo() {
        return código;
    }
    
    
}
