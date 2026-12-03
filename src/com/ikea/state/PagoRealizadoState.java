package com.ikea.state;

import com.ikea.context.IkeaContext;
import com.ikea.context.Menu;
import com.ikea.strategy.notificacion.FinalizadoPushNotificationStrategy;

public class PagoRealizadoState implements CompraStateTransicion{
	private final IkeaStateManager stateManager;
	
	public PagoRealizadoState(IkeaStateManager stateManager) {
		this.stateManager= stateManager;
	}
	
	@Override
	public void procesar() {
		finalizarCompra();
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
		throw new IllegalStateException("Rechazar compra no disponible");
	}

	@Override
	public void finalizarCompra() {
		System.out.println("Pago realizado, finalizando...");
		this.stateManager.setStateActual(this.stateManager.getFinalizadaState());
		this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new FinalizadoPushNotificationStrategy());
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
		return "Pago realizado";
	}
	
	@Override
    public void mostrarMenu() {
        System.out.println("1. Procesar");
        System.out.println("2. Montar productos (opcional)");
        System.out.println("0. Salir");
    }

    @Override
    public void procesarOpcion(Integer opcion, Menu menu) {
        IkeaContext context = menu.getContext();

        switch (opcion) {
            case 1:
                context.procesar();
                break;
            case 2:
                menu.montarProductos();
                context.procesar();
                break;
            case 0:
                menu.salir();
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}
