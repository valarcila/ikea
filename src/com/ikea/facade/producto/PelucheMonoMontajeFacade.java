package com.ikea.facade.producto;

import com.ikea.abstractfactory.PelucheMono;

public class PelucheMonoMontajeFacade extends MontajeFacadeBase{
	private PelucheMono pelucheMono;
	
	public PelucheMonoMontajeFacade(PelucheMono pelucheMono) {
		this.pelucheMono=pelucheMono;
	}
	
	@Override
	public String getNombreProducto() {
		return pelucheMono.getCategoria();
	}

	@Override
	public void imprimirValoresProducto() {
        System.out.println("Tipo tejido: " + pelucheMono.getTipo().descripcionTipo());
        System.out.println("Color: " + pelucheMono.getColor());
        System.out.println("Tamaño: " + pelucheMono.getTam().getTamanio());
        System.out.println("Precio: " + String.format("%.2f", pelucheMono.getPrecio()) + " euros");
	}

	@Override
	public void ejecutarPasosEspecificos() {
        revisarMaterial();
        colocarComplementos();
        cepillarSuperficie();
        revisarCosturas();
        empaquetarProducto();
	}

    private void revisarMaterial() {
        System.out.println("\n1. Revisar material y relleno");
    }

    private void colocarComplementos() {
        if (pelucheMono.getComplementos()) {
            System.out.println("2. Colocar complementos decorativos");
            System.out.println("	Ajustar gorro");
            System.out.println("	Ajustar accesorios");
            
        } else {
            System.out.println("2. Producto sin complementos");
        }
    }

    private void cepillarSuperficie() {
        System.out.println("3. Cepillar superficie");
    }

    private void revisarCosturas() {
        System.out.println("4. Revisar costuras");
    }

    private void empaquetarProducto() {
        System.out.println("5. Empaquetar producto");
    }
}
