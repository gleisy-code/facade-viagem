
package Service;

import Model.Reserva;

/**
 *
 * @author gleisy
 */
public class ComprovanteService {
    private static int cont = 100;
    public Reserva gerarComprovante(String destino){
        System.out.println("comprovante gerado");
        String codigo= "RES-"+ cont++;
        return new Reserva(destino,codigo);
        
        
    }
}
