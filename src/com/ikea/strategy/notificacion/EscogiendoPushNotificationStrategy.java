package com.ikea.strategy.notificacion;

import com.ikea.context.TipoCarrito;
import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObserver;

public class EscogiendoPushNotificationStrategy implements NotificationStrategy{
	public void update(PullPushObserver observador, IkeaNotification ikeaNotificacion) {
		String mensaje = "Tienes " + ikeaNotificacion.getContext().getCarritoService().getCarrito(TipoCarrito.ARTICULOS).getProductos().size() + " productos en el carrito";
		observador.update(ikeaNotificacion, mensaje);
	}
}
