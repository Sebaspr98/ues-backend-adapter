package com.ues.backend.observer;
import com.ues.backend.observer.Observer;
import com.ues.backend.observer.NotificacionObserver;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
/**
 *
 * @author sebas
 */
@Component
public class RegistroEstudianteSubject implements Subject {

    private final List<Observer> observers = new ArrayList<>();

    public RegistroEstudianteSubject(NotificacionObserver notificacionObserver) {
        agregarObserver(notificacionObserver);
    }
    @Override
    public void agregarObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void eliminarObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(String mensaje) {
        for (Observer observer : observers) {
            observer.actualizar(mensaje);
        }
    }

}
