package com.ikea.strategy.notificacion;

import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class PagoRealizadoPushNotificationStrategy implements NotificationStrategy{
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String mensaje = "Pago realizado";
		observador.update(ikeaNotificacion, mensaje);
	}
}
