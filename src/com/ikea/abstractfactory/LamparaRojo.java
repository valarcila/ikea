package com.ikea.abstractfactory;

public class LamparaRojo extends Lampara{
	public LamparaRojo(TypeLampara tipo, Double precio, TypeTamanio tamanio, Integer altura) {
		super(tipo, precio, TypeColor.ROJO, tamanio, altura);
	}
}
