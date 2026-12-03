package com.ikea.state;

import com.ikea.context.IkeaContext;
import com.ikea.context.Menu;
import com.ikea.context.TipoCarrito;
import com.ikea.strategy.notificacion.CompraConfirmadaPushNotificationStrategy;

public class RechazadoState implements CompraStateTransicion{
	private final IkeaStateManager stateManager;
	
	public RechazadoState(IkeaStateManager stateManager) {
		this.stateManager = stateManager;
	}
	
	@Override
	public void procesar() {
		rechazarPago();
	}

	@Override
	public Boolean sePuedePagar() {
		return true;
	}

	@Override
	public Boolean sePuedeAgregarAlCarrito() {
		return false;
	}
	
	@Override
	public void empezarCompra() {
		throw new IllegalStateException("Empezar compra no disponible");
	}

	@Override
	public void cogerCompra() {
		throw new IllegalStateException("Coger compra no disponible");
	}

	@Override
	public void rechazarPago() {
		System.out.println("Pago rechazado, volviendo a realizar el pago...");
		this.stateManager.setStateActual(this.stateManager.getCompraConfirmadaState());
		this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new CompraConfirmadaPushNotificationStrategy());
	}

	@Override
	public void finalizarCompra() {
		throw new IllegalStateException("Finalizar compra no disponible");
	}
	
	@Override
	public void visitarCafeteria() {
		throw new IllegalStateException("Visitar cafetria no disponible");
	}

	@Override
	public void perder() {
		throw new IllegalStateException("Perder no disponible");
	}

	@Override
	public String getNombreSencillo() {
		return "Rechazado";
	}
	
	@Override
    public void mostrarMenu() {
        System.out.println("1. Ver carrito");
        System.out.println("2. Pagar");
        System.out.println("0. Salir");
    }
	
	@Override
	public void procesarOpcion(Integer opcion, Menu menu) {
		IkeaContext context = menu.getContext();
		switch (opcion) {
			case 1:
				context.mostrarCarrito(TipoCarrito.ARTICULOS);
				break;
			case 2:
				Double descuento=context.getCliente().getMembresia().getDescuento();
				Double precioFinal =context.calcularTotal(TipoCarrito.ARTICULOS) * (100 - descuento) / 100;

				System.out.println("Tienes descuento del " + descuento +"%, se queda en " + precioFinal);

				context.pagar(precioFinal);
				break;
			case 0:
				menu.salir();
				break;
			default:
				System.out.println("Opción inválida");
		}
	}
}
