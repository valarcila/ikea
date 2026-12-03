package com.ikea.strategy.notificacion;

import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class IniciadaPushNotificationStrategy implements NotificationStrategy{
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String cliente = ikeaNotificacion.getContext().getCliente().getNombre();
		String mensaje = "Bienvenido: " + cliente;
		observador.update(ikeaNotificacion, mensaje);
	}
}
