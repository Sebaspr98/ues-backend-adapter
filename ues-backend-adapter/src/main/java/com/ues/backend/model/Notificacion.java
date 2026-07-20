
package com.ues.backend.model;

/**
 *
 * @author sebas
 */

public class Notificacion {

    private Long id;
    private String mensaje;

    public Notificacion() {
    }

    public Notificacion(Long id, String mensaje) {
        this.id = id;
        this.mensaje = mensaje;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

}