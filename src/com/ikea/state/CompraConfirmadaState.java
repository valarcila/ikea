package com.ikea.state;
import com.ikea.context.IkeaContext;
import com.ikea.context.Menu;
import com.ikea.context.TipoCarrito;
import com.ikea.strategy.notificacion.*;

public class CompraConfirmadaState implements CompraStateTransicion{
	public static final Double UMBRAL_PROB_DEF = 0.75;
	
	private final IkeaStateManager stateManager;
	
	public CompraConfirmadaState(IkeaStateManager stateManager) {
		this.stateManager = stateManager;
	}
	
	@Override
	public void procesar() {
		cogerCompra();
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
		System.out.println("Compra confirmada");
		
		if (seHaAceptado()) {
			this.stateManager.setStateActual(this.stateManager.getPagoRealizadoState());
			this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new PagoRealizadoPushNotificationStrategy());
		}
		else {
			this.stateManager.setStateActual(this.stateManager.getRechazadoState());
			this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new RechazadoPushNotificationStrategy());
		}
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
	public void visitarCafeteria() {
		throw new IllegalStateException("Visitar cafetria no disponible");
	}
	
	@Override
	public void perder() {
		throw new IllegalStateException("Perder no disponible");
	}

	@Override
	public String getNombreSencillo() {
		return "Compra confirmada";
	}
	
	public Boolean seHaAceptado() {
		return this.stateManager.getIkeaContext().getCliente().getMembresia().getPrioridad()|| this.stateManager.calcularNumeroRandom() <= UMBRAL_PROB_DEF;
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

				System.out.println("Tienes descuento del " + descuento +"%, se queda en " + String.format("%.2f", precioFinal));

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
