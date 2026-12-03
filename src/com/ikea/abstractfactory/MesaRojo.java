package com.ikea.abstractfactory;

public class MesaRojo extends Mesa{
	public MesaRojo(TypeMesa tipo, Double precio, Integer patas) {
		super(tipo, precio,TypeColor.ROJO, patas);
	}
}
