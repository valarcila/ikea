package com.ikea.context;

import com.ikea.decorator.TesteoDecorator;
import com.ikea.observer.Cliente;
import com.ikea.singleton.Ikea;

public class TestMain {
	public static void main(String[] args) {
		Ikea ikea= Ikea.getInstance();
		Cliente cliente= new Cliente("Luis","Atencia","LA@gmail.com","616734212");
		
		cliente.setMembresia(new TesteoDecorator(cliente.getMembresia()));
		
		IkeaContext context = new IkeaContext(ikea, cliente);

		Menu menu = new Menu(context);

		menu.iniciar();
	}
}
