package com.ikea.abstractfactory;

public interface ProductoAbstractFactory {
	public Producto crearPelucheMono();
	public Producto crearPelucheMono(TypePelucheMono tipo, Double precio, TypeTamanio tamanio, Boolean complementos);
	
	public Producto crearLampara();
	public Producto crearLampara(TypeLampara tipo, Double precio, TypeTamanio tamanio, Integer altura);

	public Producto crearMesa();
	public Producto crearMesa(TypeMesa tipo, Double precio, Integer patas);
	
	public Producto crearSilla();
	public Producto crearSilla(TypeSilla tipo, Double precio, Integer patas);
}


	