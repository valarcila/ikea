package com.ikea.strategy.notificacion;

import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class RechazadoPushNotificationStrategy implements NotificationStrategy{
	@Override
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String mensaje = "Pago rechazado";
		observador.update(ikeaNotificacion, mensaje);
	}
}
