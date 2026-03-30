
package Facade;

import Model.Cliente;
import Model.Reserva;
import Service.ComprovanteService;
import Service.HotelService;
import Service.NotificacaoService;
import Service.TransporteService;
import Service.VooService;

/**
 *
 * @author gleisy
 */
public class ViagemFacade {
    private VooService vooService;
    private HotelService hotelService;
    private TransporteService transporteService;
    private ComprovanteService comprovanteService;
    private NotificacaoService notificacaoService;

    public ViagemFacade(){
        this.vooService= new VooService();
        this.hotelService= new HotelService();
        this.transporteService = new TransporteService();
        this.comprovanteService = new ComprovanteService();
        this.notificacaoService = new NotificacaoService();
    }
    
    
    
    public Reserva reservasViagem(Cliente cliente, String destino){
        vooService.reservarVoo(destino);
        hotelService.reservarHotel(destino);
        transporteService.reservarTransporte(destino);
        Reserva reserva = comprovanteService.gerarComprovante(destino);
        notificacaoService.enviarConfirmacao(cliente, reserva);
        
        
        return reserva;
    }
}
