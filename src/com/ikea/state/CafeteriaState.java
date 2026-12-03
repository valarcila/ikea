package com.ikea.state;

import java.util.Scanner;

import com.ikea.context.IkeaContext;
import com.ikea.context.Menu;
import com.ikea.context.TipoCarrito;

public class CafeteriaState  implements CompraStateTransicion{
	private static final Integer DECISION_DEF = 1;
	
	public CafeteriaState() {
		
	}
	
	@Override
	public void procesar() {
		finalizarCompra();
	}
	
	@Override
	public Boolean sePuedePagar() {
		return true;
	}

	@Override
	public Boolean sePuedeAgregarAlCarrito() {
		return true;
	}

	@Override
	public void empezarCompra() {
		throw new IllegalStateException("Empezar compra no disponible");
	}

	@Override
	public void cogerCompra() {
		System.out.println("Finalizando la compra...");
	}

	@Override
	public void rechazarPago() {
		throw new IllegalStateException("Rechazar pago no disponible");
	}

	@Override
	public void finalizarCompra() {
		System.out.println("Pago finalizado.");
	}
	
	@Override
	public void visitarCafeteria() {
		throw new IllegalStateException("Ya estás en la cafetería");
	}
	
	@Override
	public void perder() {
		 throw new IllegalStateException("Perder no disponible");
	}

	@Override
	public String getNombreSencillo() {
		return "En la Cafetería";
	}
	
	@Override
    public void mostrarMenu() {
		System.out.println("1. Hacer pedido");
	    System.out.println("0. Salir");
    }

	@Override
	public void procesarOpcion(Integer opcion, Menu menu) {
	    switch (opcion) {
	        case 1:
	            procesarPedido(menu);
	            break;
	        case 0 :
	            System.out.println("Saliendo de la cafetería...");
	            menu.salir();
	            break;
	        default :
	            System.out.println("Opción inválida");
	    }
	}
	
	private void procesarPedido(Menu menu) {
		IkeaContext context = menu.getContext();
		
		context.imprimirMenu();
		
        System.out.println("¿Deseas pedir un menú cerrado?");
        System.out.println("1. Sí");
        System.out.println("0. No");

        int decision2 = menu.leerEntero();

        if (decision2 == DECISION_DEF) {
            pedirMenuCerrado(context, menu);

        }else{
        		pedirMenuPersonalizado(context, menu);
        }

        context.mostrarCarrito(TipoCarrito.CAFETERIA);
        context.pagar(context.calcularTotal(TipoCarrito.CAFETERIA));
        
        menu.salir();
	}
	
	private void pedirMenuCerrado(IkeaContext context, Menu menu) {
		System.out.println("¿Qué menú deseas pedir?");
        int decision3 = menu.leerEntero();
        context.realizarPedidoMenu(decision3);
	}
	
	private void pedirMenuPersonalizado(IkeaContext context, Menu menu) {
		Scanner scanner = menu.getScanner();
		scanner.nextLine();
		
        System.out.println("Introduce la bebida:");
        String bebida = scanner.nextLine();
        
        System.out.println("Introduce el plato principal:");
        String principal = scanner.nextLine();
        
        System.out.println("Introduce el postre:");
        String postre = scanner.nextLine();

        context.realizarPedido(bebida, principal, postre);
	}
}
