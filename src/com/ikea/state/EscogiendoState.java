package com.ikea.state;

import com.ikea.abstractfactory.Producto;
import com.ikea.context.IkeaContext;
import com.ikea.context.Menu;
import com.ikea.context.TipoCarrito;
import com.ikea.strategy.notificacion.*;

public class EscogiendoState implements CompraStateTransicion{
	private final IkeaStateManager stateManager;
	
	public EscogiendoState(IkeaStateManager stateManager) {
		this.stateManager = stateManager;
	}
	
	@Override
	public void procesar() {
		cogerCompra();
	}

	@Override
	public Boolean sePuedePagar() {
		return false;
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
		if(!seHaPerdido()){
			System.out.println("Confirmando compra...");
			this.stateManager.setStateActual(this.stateManager.getCompraConfirmadaState());
			this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new CompraConfirmadaPushNotificationStrategy());
			
		} else {
			this.perder();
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
		System.out.println("Se ha perdido comprando...");
		this.stateManager.setStateActual(stateManager.getPerdidoState());
		
		this.stateManager.getIkeaContext().getSistemaNotificacion().setNotificacion(new PerdidoPushNotificationStrategy());
	}

	@Override
	public String getNombreSencillo() {
		return "Escogiendo";
	}
	
	public Boolean seHaPerdido() {
		return this.stateManager.calcularNumeroRandom() < this.stateManager.getIkeaContext().getCliente().getMembresia().getProbabilidadDePerderse();
	}
	
	@Override
    public void mostrarMenu() {
        System.out.println("1. Ver catálogo");
        System.out.println("2. Agregar producto");
        System.out.println("3. Ver carrito");
        System.out.println("4. Procesar");
        System.out.println("5. Cambiar estilo de productos");
        System.out.println("0. Salir");
    }

    @Override
    public void procesarOpcion(Integer opcion, Menu menu) {
        IkeaContext context = menu.getContext();

        switch (opcion) {
            case 1:
                context.mostrarCatalogo();
                break;
            case 2:
                context.mostrarCatalogo();
                System.out.print("Seleccione producto: ");
                int producto = menu.leerEntero();

                Producto p = context.elegirProducto(producto);

                if (p != null) {
                    context.agregarAlCarrito(TipoCarrito.ARTICULOS,p);
                    
                } else {
                    System.out.println("Producto inválido");
                }
                break;
            case 3:
                context.mostrarCarrito(TipoCarrito.ARTICULOS);
                break;
            case 4:
                context.procesar();
                break;
            case 5:
                System.out.println("Seleccione estilo de almacén:");
                System.out.println("1. Marrón (clásico IKEA)");
                System.out.println("2. Rojo (alternativo)");

                int estilo = menu.leerEntero();
                switch (estilo) {
                    case 1:
                        context.seleccionarMarron();
                        System.out.println("Estilo marrón seleccionado");
                        break;
                    case 2:
                        context.seleccionarRojo();
                        System.out.println("Estilo rojo seleccionado");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
                break;
            case 0:
                menu.salir();
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}
