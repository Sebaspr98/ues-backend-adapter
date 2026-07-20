package com.ues.backend.observer;
import com.ues.backend.service.NotificacionService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Component;

/**
 *
 * @author sebas
 */

@Component
public class NotificacionObserver implements Observer {

    private final NotificacionService notificacionService;

    public NotificacionObserver(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    @Override
    public void actualizar(String mensaje) {

        notificacionService.guardar(mensaje);

        System.out.println("=================================");
        System.out.println("NOTIFICACIÓN DEL SISTEMA");
        System.out.println(mensaje);
        System.out.println("=================================");

    }

}
