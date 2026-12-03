package com.ikea.facade.producto;

import com.ikea.abstractfactory.Silla;

public class SillaMontajeFacade extends MontajeFacadeBase{
	private Silla silla;
	
	public SillaMontajeFacade(Silla silla) {
		this.silla=silla;
	}
	
	@Override
	public String getNombreProducto() {
		return silla.getCategoria();
	}

	@Override
	public void imprimirValoresProducto() {
		System.out.println("Tipo: " + silla.getTipo().descripcionTipo());
        System.out.println("Color: " + silla.getColor());
        System.out.println("Patas: " + silla.getPatas());
        System.out.println("Precio: " + String.format("%.2f", silla.getPrecio()) + " euros");
	}
	
    @Override
    public void ejecutarPasosEspecificos() {
        ensamblarBase();
        ensamblarRespaldo();
        fijarPatas();
        verificarResistencia();
    }

    private void ensamblarBase() {
        System.out.println("\n1. Preparar base principal");
    }

    private void ensamblarRespaldo() {
    		System.out.println("2. Ensamblar respaldo");
    }

    private void fijarPatas() {
        System.out.println("3. Ajustar "+ silla.getPatas()+ " patas");
    }

    private void verificarResistencia() {
        System.out.println("4. Verificar estabilidad y resistencia");
    }
}
