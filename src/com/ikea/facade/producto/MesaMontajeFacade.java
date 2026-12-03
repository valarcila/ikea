package com.ikea.facade.producto;

import com.ikea.abstractfactory.Mesa;

public class MesaMontajeFacade extends MontajeFacadeBase{
	private Mesa mesa;
	
	public MesaMontajeFacade(Mesa mesa) {
		this.mesa=mesa;
	}
	
	@Override
	public String getNombreProducto() {
		return mesa.getCategoria();
	}

	@Override
	public void imprimirValoresProducto() {
        System.out.println("Tipo: " + mesa.getTipo().descripcionTipo());
        System.out.println("Color: " + mesa.getColor());
        System.out.println("Numero patas: " + mesa.getPatas());
        System.out.println("Precio: " + String.format("%.2f", mesa.getPrecio()) + " euros");
	}
	
	@Override
	public void ejecutarPasosEspecificos() {
        prepararHerramientas();
        ensamblarPatas();
        colocarTablero();
        ajustarTornillos();
        verificarEstabilidad();
	}

	private void prepararHerramientas() {
		System.out.println("\n1. Preparar herramientas Allen y tornillos");
    }
   
	private void ensamblarPatas() {
		System.out.println("2. Unir las "+ mesa.getPatas()+ " patas");

		if (mesa.getPatas() > 4) {
    	   		System.out.println("		Reforzar estructura central");
		}
	}
   
	private void colocarTablero() {
		System.out.println("3. Colocar tablero superior");
	}
   
	private void ajustarTornillos() {
		System.out.println("4. Ajustar tornillos de fijacion");
	}

	private void verificarEstabilidad() {
		System.out.println("5. Verificar estabilidad");
	}
}
