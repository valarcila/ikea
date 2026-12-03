package com.ikea.abstractfactory;

public class PelucheMonoMarron extends PelucheMono {
	public PelucheMonoMarron(TypePelucheMono tipo, Double precio, TypeTamanio tamanio, Boolean complementos) {
		super(tipo, precio, TypeColor.MARRON, tamanio, complementos);
	}
}
