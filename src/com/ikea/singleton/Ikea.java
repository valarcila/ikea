package com.ikea.singleton;

public class Ikea {
	private static Ikea instance = new Ikea();
	
	private Ikea() {}

	public static final Ikea getInstance() {
		return instance;
	}
}
