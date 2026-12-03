package com.ikea.observer;

import java.util.ArrayList;
import java.util.List;

import com.ikea.context.*;

import com.ikea.strategy.notificacion.*;

public class IkeaNotification implements PullPushObservable {
	private IkeaContext context;
	private NotificationStrategy notificacionStrategy;
	private List<PullPushObserver> observers;
	
	public IkeaNotification(IkeaContext context) {
		this.context = context;
		this.observers = new ArrayList<PullPushObserver>();
		this.notificacionStrategy=new IniciadaPushNotificationStrategy();
		this.setNotificacion(notificacionStrategy);
	}
	
	public final IkeaContext getContext() {
		return context;
	}

	public final void setContext(IkeaContext context) {
		this.context = context;
	}

	public final NotificationStrategy getNotificacion() {
		return notificacionStrategy;
	}

	public final void setNotificacion(NotificationStrategy notificacion) {
		this.notificacionStrategy = notificacion;
		this.notifyObservers();
	}

	public final List<PullPushObserver> getObservers() {
		return observers;
	}

	public final void setObservers(List<PullPushObserver> observers) {
		this.observers = observers;
	}

	@Override
	public void attach(PullPushObserver observer) {
		this.observers.add(observer);
	}
	
	@Override
	public void detach(PullPushObserver observer) {
		this.observers.remove(observer);
	}

	@Override
	public void notifyObservers() {
		for (int i = 0; i < observers.size(); i++) {
			this.notificacionStrategy.update(observers.get(i), this);
		}
	}
}
