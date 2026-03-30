
package padroesdeprojeto.facade;

import Facade.ViagemFacade;
import Model.Cliente;

/**
 *
 * @author gleisy
 */
public class Facade {

    public static void main(String[] args) {
        ViagemFacade facade = new ViagemFacade();
        
        //primeiro
        Cliente cliente1 = new Cliente("josé"," joao@email.com");
        facade.reservasViagem(cliente1, "Recife");
        
        //segundo
        Cliente cliente2 = new Cliente("Maria","maria@email.com");
        facade.reservasViagem(cliente2, "São Paulo");
        
    }
}
