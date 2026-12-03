package com.ikea.state;

import com.ikea.context.Menu;
import com.ikea.strategy.notificacion.*;

public class IniciadaState implements CompraStateTransicion{
	private IkeaStateManager stateManager;
	
	public IniciadaState(IkeaStateManager stateManager) {
		this.stateManager = stateManager;
	}
	
	@Override
	public void procesar() {
		this.empezarCompra();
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
		if(!seHaPerdido()){
			System.out.println("Pasando a escoger los productos...");
			this.stateManager.setStateActual(this.stateManager.getEscogiendoState());
			this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new EscogiendoPushNotificationStrategy());
		}else {
			this.perder();
		}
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
		throw new IllegalStateException("Finalizar compra no disponible");
	}
	@Override
	public void visitarCafeteria() {
		throw new IllegalStateException("Visitar cafetria no disponible");
		
	}
	
	@Override
	public void perder() {
		System.out.println("Se ha perdido comprando...");
		this.stateManager.setStateActual(this.stateManager.getPerdidoState());
		this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new PerdidoPushNotificationStrategy());

	}

	@Override
	public String getNombreSencillo() {
		return "Inicio";
	}
	public Boolean seHaPerdido() {
		return this.stateManager.calcularNumeroRandom() < this.stateManager.getIkeaContext().getCliente().getMembresia().getProbabilidadDePerderse();
	}

	@Override
    public void mostrarMenu() {
        System.out.println("1. Procesar");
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
