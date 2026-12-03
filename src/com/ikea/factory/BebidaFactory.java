 package com.ikea.factory;

public class BebidaFactory implements ProductoCafeteriaFactory{
	@Override
	public Bebida crearProducto(String bebida) {
		Bebida eleccion;
		
		switch (bebida.toLowerCase()) {
			case "agua": 
				eleccion = new Agua();
				break;
			case "cerveza": 
				eleccion = new Cerveza();
				break;
			default: 
				throw new IllegalArgumentException("Dicha bebida no se encuentra en nuestro menú");
		};
		
		return eleccion;
		
	}
}
