
package com.ues.backend.service;
import com.ues.backend.dto.NotificacionResponse;
import com.ues.backend.model.Notificacion;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
/**
 *
 * @author sebas
 */
@Service
public class NotificacionService {

    private final List<Notificacion> notificaciones = new ArrayList<>();

    private Long contador = 1L;

    public void guardar(String mensaje) {

        Notificacion notificacion =
                new Notificacion(contador++, mensaje);

        notificaciones.add(notificacion);

    }

    public List<NotificacionResponse> listar() {

        List<NotificacionResponse> respuesta = new ArrayList<>();

        for (Notificacion notificacion : notificaciones) {

            respuesta.add(
                    new NotificacionResponse(
                            notificacion.getId(),
                            notificacion.getMensaje()
                    )
            );

        }
        return respuesta;
    }

}