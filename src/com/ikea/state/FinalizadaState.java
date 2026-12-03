package com.ikea.state;

import com.ikea.context.Menu;

public class FinalizadaState implements CompraStateTransicion{
	private IkeaStateManager stateManager;
	
	public FinalizadaState(IkeaStateManager stateManager) {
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
		System.out.println("Yendo hacia a la cafetería");
		this.stateManager.setStateActual(this.stateManager.getCafeteriaState());
	}
	
	@Override
	public void perder() {
		 throw new IllegalStateException("Perder no disponible");
	}

	@Override
	public String getNombreSencillo() {
		return "Finalizado";
	}
	
	@Override
    public void mostrarMenu() {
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
