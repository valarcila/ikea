package com.ikea.facade.producto;

public abstract class MontajeFacadeBase implements MontajeFacade {
	public abstract String getNombreProducto();
	public abstract void imprimirValoresProducto();
	public abstract void ejecutarPasosEspecificos();
	
	@Override
	public void imprimirInstrucciones() {
		imprimirCabecera();
		ejecutarPasosEspecificos();
		imprimirFinalizacion();
	}
	
	public void imprimirCabecera() {
		System.out.println("\n===== MONTAJE " + getNombreProducto() + " =====");
		imprimirValoresProducto();
	}
	
	public void imprimirFinalizacion() {
		 System.out.println("===== FIN MONTAJE =====");
	}
}
