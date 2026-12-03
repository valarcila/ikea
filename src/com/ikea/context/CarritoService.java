package com.ikea.context;

import java.util.HashMap;
import java.util.Map;

import com.ikea.abstractfactory.Producto;
import com.ikea.adapter.producto.ProductoCafeteriaAdapter;
import com.ikea.factory.ProductoCafeteria;

public class CarritoService {

    private Map<TipoCarrito, Carrito> carritos;

    public CarritoService() {
        this.carritos = new HashMap<>();
        this.carritos.put(TipoCarrito.ARTICULOS,new Carrito());
        this.carritos.put(TipoCarrito.CAFETERIA,new Carrito());
    }
    public Carrito getCarrito(TipoCarrito tipo){
        return this.carritos.get(tipo);
    }
    public void agregarProducto(TipoCarrito tipo,Object producto){

        if(producto instanceof ProductoCafeteria) {
            producto = new ProductoCafeteriaAdapter((ProductoCafeteria) producto);
        }
        if(!(producto instanceof Producto)) {
            throw new IllegalArgumentException("Tipo de producto no válido");
        }
        this.getCarrito(tipo).agregarProducto((Producto) producto);
    }

    public void mostrarCarrito(TipoCarrito tipo){
        this.getCarrito(tipo).mostrarCarrito();
    }
    public Double calcularTotal(TipoCarrito tipo){
        return this.getCarrito(tipo).calcularTotal();
    }
}
