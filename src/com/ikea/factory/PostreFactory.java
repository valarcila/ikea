package com.ikea.factory;

public class PostreFactory implements ProductoCafeteriaFactory{
	@Override
	public Postre crearProducto(String postre) {
		Postre eleccion;
		
		switch (postre.toLowerCase()) {
			case "fruta": 
				eleccion = new Fruta();
				break;
			case "yogur": 
				eleccion = new Yogur();
				break;
			default: 
				throw new IllegalArgumentException("Dicho postre no se encuentra en nuestro menú");
		};
		
		return eleccion;
	}
}