package com.ikea.state;

import com.ikea.context.Menu;
import com.ikea.strategy.notificacion.PerdidoPushNotificationStrategy;

public class PerdidoState implements CompraStateTransicion{
	private IkeaStateManager stateManager;
	
	public PerdidoState(IkeaStateManager stateManager) {
		this.stateManager = stateManager;
	}
	
	@Override
	public void procesar() {
		visitarCafeteria();
	}
	
	@Override
	public Boolean sePuedePagar() {
		return false;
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
		throw new IllegalStateException("Rechazar pago no disponible");
	}

	@Override
	public void finalizarCompra() {
		throw new IllegalStateException("Finalizar compra no disponible");
	}

	@Override
	public void perder() {
		System.out.println("Te has perdido entre las exposiciones...");
		this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new PerdidoPushNotificationStrategy());	
	}
	
	@Override
	public void visitarCafeteria() {
		System.out.println("Yendo hacia a la cafetería");
		this.stateManager.setStateActual(this.stateManager.getCafeteriaState());
	}

	@Override
	public String getNombreSencillo() {
		return "Perdido";
	}
	
	@Override
    public void mostrarMenu() {
        System.out.println("Te has perdido en IKEA.");
        System.out.println("1. Ir a la cafetería");
        System.out.println("0. Salir");
    }

    @Override
    public void procesarOpcion(Integer opcion, Menu menu) {
        switch (opcion) {
            case 1:
                menu.getContext().procesar();
                break;
            case 0:
                menu.salir();
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}
