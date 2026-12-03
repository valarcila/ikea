package com.ikea.strategy.notificacion;

import com.ikea.observer.IkeaNotification;
import com.ikea.observer.PullPushObservable;
import com.ikea.observer.PullPushObserver;

public interface NotificationStrategy {
	void update(PullPushObserver observador,IkeaNotification ikeaNotificacion);
}
