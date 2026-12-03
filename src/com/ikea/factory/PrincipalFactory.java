package com.ikea.factory;

public class PrincipalFactory implements ProductoCafeteriaFactory{
	@Override	
	public Principal crearProducto(String principal) {
		Principal eleccion;
		
		switch (principal.toLowerCase()) {
			case "albondigas": 
				eleccion = new Albondigas();
				break;
			case "pescado": 
				eleccion = new Pescado();
				break;
			default: 
				throw new IllegalArgumentException("Dicho principal no se encuentra en nuestro menú");
		};
		
		return eleccion;
	}
}
