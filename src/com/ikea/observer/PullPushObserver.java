package com.ikea.observer;

public interface PullPushObserver {
	public void update(PullPushObservable observable, Object object);
}
