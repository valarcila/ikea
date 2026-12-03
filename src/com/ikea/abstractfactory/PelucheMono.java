package com.ikea.abstractfactory;

import com.ikea.facade.producto.PelucheMonoMontajeFacade;

public abstract class PelucheMono extends Decoracion{
	private Boolean complementos;
	
	public PelucheMono(TypePelucheMono tipo, Double precio, TypeColor color, TypeTamanio tamanio, Boolean complementos) {
		super("Peluche mono", tipo, precio, color, null, tamanio);
		setMontajeFacade(new PelucheMonoMontajeFacade(this));
		this.complementos = complementos;
	}

	public Boolean getComplementos() {
		return complementos;
	}
}

