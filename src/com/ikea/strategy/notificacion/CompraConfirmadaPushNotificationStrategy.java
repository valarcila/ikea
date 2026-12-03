package com.ikea.strategy.notificacion;

import com.ikea.context.TipoCarrito;
import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class CompraConfirmadaPushNotificationStrategy implements NotificationStrategy {
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String mensaje = "Tu compra ha sido confirmada, total: " + String.format("%.2f", ikeaNotificacion.getContext().calcularTotal(TipoCarrito.ARTICULOS))+ " euros";
		observador.update(ikeaNotificacion, mensaje);
	}
}
