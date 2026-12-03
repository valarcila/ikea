package com.ikea.abstractfactory;

public class LamparaMarron extends Lampara{
	public LamparaMarron(TypeLampara tipo, Double precio, TypeTamanio tamanio, Integer altura) {
		super(tipo, precio, TypeColor.MARRON, tamanio, altura);
	}
}
