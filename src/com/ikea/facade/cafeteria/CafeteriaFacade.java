package com.ikea.facade.cafeteria;
import java.util.ArrayList;
import java.util.List;

import com.ikea.factory.*;

public class CafeteriaFacade {
	private BebidaFactory bebidaFactory;
	private PrincipalFactory principalFactory;
	private PostreFactory postreFactory;
	
	public CafeteriaFacade() {
		this.bebidaFactory = new BebidaFactory();
		this.principalFactory = new PrincipalFactory();
		this.postreFactory = new PostreFactory();
	}
	
	public void imprimirMenu() {
		System.out.println("----- Imprimiento Menu -----");
		System.out.println("--------- Bebidas ---------");
		System.out.println("1. Agua");
		System.out.println("2. Cerveza");
		System.out.println("------- Principales -------");
		System.out.println("1. Albondigas");
		System.out.println("2. Pescado");
		System.out.println("--------- Postres ---------");
		System.out.println("1. Fruta");
		System.out.println("2. Yogur");
		System.out.println("----- Opciones de Menu -----");
		System.out.println("1. Agua, Albondigas y Fruta");
		System.out.println("2. Cerveza, Pescado y Yogur");
		System.out.println("----------------------------");
	}
	
	public List<ProductoCafeteria> realizarPedidoMenu(Integer menu) {	
		switch (menu) {
        case 1:
            return realizarPedido("agua", "albondigas", "fruta");
        case 2:
            return realizarPedido("cerveza", "pescado", "yogur");
        default:
            throw new IllegalArgumentException("No ha elegido un menu disponible");
		}
	}
	
	
	public List<ProductoCafeteria> realizarPedido(String bebidaPedido, String principalPedido, String postrePedido) {
		 System.out.println("----- Realizando Pedido -----");

		 Bebida bebida = bebidaFactory.crearProducto(bebidaPedido);
		 Principal principal = principalFactory.crearProducto(principalPedido);
		 Postre postre = postreFactory.crearProducto(postrePedido);

		 bebida.servir();
		 principal.servir();
		 postre.servir();

		 System.out.println("----- Pedido Completado -----");
		 
		 List<ProductoCafeteria> lista = new ArrayList<ProductoCafeteria>();
	
		 lista.add(bebida);
		 lista.add(principal);
		 lista.add(postre);

		 return lista;
	}
}
