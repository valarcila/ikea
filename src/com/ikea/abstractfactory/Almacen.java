package com.ikea.abstractfactory;

public class Almacen {
	private static Almacen instancia= new Almacen();
	private ProductoAbstractFactory factory;
	
	private Almacen() {
		 this.factory = new ProductoAbstractFactoryMarron();	
	}
	
	public static Almacen getInstance() {
		return instancia;
	}

	public ProductoAbstractFactory getFactory() {
		return factory;
	}

	public void setFactory(ProductoAbstractFactory factory) {
		this.factory = factory;
	}
	
	public void seleccionarMarron() {
	    this.factory = new ProductoAbstractFactoryMarron();
	}
	
	public void seleccionarRojo() {
	    this.factory = new ProductoAbstractFactoryRojo();
	}

	public Producto crearPelucheMono() {
		return factory.crearPelucheMono();
	}
	
	public Producto crearPelucheMono(TypePelucheMono tipo, Double precio, TypeTamanio tamanio, Boolean complementos) {
		return factory.crearPelucheMono(tipo,precio,tamanio,complementos);
	}
	
	public Producto crearLampara() {
		return factory.crearLampara();
	}
	
	public Producto crearLampara(TypeLampara tipo, Double precio, TypeTamanio tamanio, Integer altura) {
		return factory.crearLampara(tipo, precio, tamanio, altura);
	}

	public Producto crearMesa() {
		return factory.crearMesa();
	}
	
	public Producto crearMesa(TypeMesa tipo, Double precio, Integer patas) {
		return factory.crearMesa(tipo, precio, patas);
	}
	
	public Producto crearSilla() {
		return factory.crearSilla();
	}
	
	public Producto crearSilla(TypeSilla tipo, Double precio, Integer patas) {
		return factory.crearSilla(tipo, precio, patas);
	}
	
	
	public void mostrarCatalogo() {

	    System.out.println("======= CATÁLOGO IKEA =======");
	    System.out.println();

	    System.out.println("Familia seleccionada: "+ factory);
	    System.out.println();

	    System.out.println("1. Mesa");
	    System.out.println("2. Silla");
	    System.out.println("3. Lámpara");
	    System.out.println("4. Peluche Mono");

	    System.out.println();
	    System.out.println("=============================");
	}
	public Producto elegirProducto(int opcion) {
	    switch(opcion) {
	        case 1:
	            return crearMesa();
	        case 2:
	            return crearSilla();
	        case 3:
	            return crearLampara();
	        case 4:
	            return crearPelucheMono();
	        default:
	            System.out.println("Opción inválida");
	            return null;
	    }
	}
}
