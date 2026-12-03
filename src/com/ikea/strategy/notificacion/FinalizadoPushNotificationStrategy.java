package com.ikea.strategy.notificacion;

import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class FinalizadoPushNotificationStrategy implements NotificationStrategy{
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String mensaje = "Compra finalizada";
		observador.update(ikeaNotificacion, mensaje);
	}
}
