package com.ikea.strategy.notificacion;

import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class PerdidoPushNotificationStrategy implements NotificationStrategy{
	@Override
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String mensaje = "Usuario perdido";
		observador.update(ikeaNotificacion, mensaje);
	}
}
