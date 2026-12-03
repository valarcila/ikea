package com.ikea.context;

import java.util.ArrayList;
import java.util.List;
import com.ikea.abstractfactory.Producto;

public class Carrito {
    private List<Producto> productos;

    public Carrito() {
        this.productos = new ArrayList<Producto>();
    }

    public List<Producto> getProductos() {
        return this.productos;
    }

    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
        System.out.println("Producto añadido: " + String.format("%.2f", producto.getPrecio()) + " euros");
    }

    public void eliminarProducto(int indice) {
        if(indice>= 0 && indice<productos.size()) {
            Producto eliminado = productos.remove(indice);

            System.out.println("Producto eliminado: " + eliminado);

        } else {
            System.out.println("Índice inválido");
        }
    }

    public Double calcularTotal() {
        Double suma = 0.0;

        for(Producto p : productos) {
            suma += p.getPrecio();
        }
        
        return suma;
    }

    public Boolean estaVacio() {
        return productos.isEmpty();
    }

    public void mostrarCarrito() {

    		System.out.println("\n==== CARRITO ====");
    		
        if (estaVacio()) {
            System.out.println("El carrito está vacío");
            
        } else {
	        for (Producto p : productos) {
	            System.out.println("- " + p);
	        }
	
	        System.out.println("-------------------");
	        System.out.println("total: " + String.format("%.2f", calcularTotal()) + " euros");
        }
    }
}
