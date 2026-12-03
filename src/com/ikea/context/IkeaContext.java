package com.ikea.context;
import java.util.List;
import com.ikea.abstractfactory.*;
import com.ikea.facade.cafeteria.CafeteriaFacade;
import com.ikea.factory.ProductoCafeteria;
import com.ikea.observer.*;
import com.ikea.singleton.Ikea;
import com.ikea.state.IkeaStateManager;
import com.ikea.strategy.pago.*;

public class IkeaContext {
	public static final PagoStrategy PAGO_DEF = new TarjetaStrategy();
	
	private IkeaNotification sistemaNotificacion;
	private Ikea ikea;
	private IkeaStateManager stateManager;
	private Almacen almacen;
	private Cliente cliente;
	private CarritoService carrito;
	private PagoStrategy metodoPago;
	private CafeteriaFacade cafeteria;
	
	public IkeaContext(Ikea ikea,Cliente cliente) {
		this.cliente = cliente;
		this.carrito = new CarritoService();
		this.ikea = ikea;
		
		this.sistemaNotificacion = new IkeaNotification(this);
		this.sistemaNotificacion.attach(cliente);
		this.sistemaNotificacion.attach(new ContabilidadDepartamento());
		
		this.stateManager = new IkeaStateManager(this);
		this.almacen = Almacen.getInstance();
		this.metodoPago = PAGO_DEF;		
		this.cafeteria = new CafeteriaFacade();
	}
	
	public void procesar() {
		this.stateManager.procesar();
	}
	
	public void pagar(Double total) {
	    if (this.stateManager.sePuedePagar()) {
	        try {
	            this.metodoPago.pagar(this.cliente, total);
	            this.procesar();
	        } catch (Exception e) {
	            System.out.println("Error al realizar el pago: "+ e.getMessage());
	        }
	    } else {
	        System.out.println("El pago no se debe hacer ahora");
	    }
	}
	
	public void mostrarCatalogo() {
		this.almacen.mostrarCatalogo();
	}
	
	public Producto elegirProducto(int opcion) {
		return this.almacen.elegirProducto(opcion);
	}
	
	public void seleccionarMarron() {
		this.almacen.seleccionarMarron();
	}
	
	public void seleccionarRojo() {
		this.almacen.seleccionarRojo();
	}
	
	public void imprimirMenu() {
		this.cafeteria.imprimirMenu();
	}
	
	public void mostrarCarrito(TipoCarrito tipo) {
		this.carrito.mostrarCarrito(tipo);
	}
	
	public void agregarAlCarrito(TipoCarrito tipo,Object producto) {
		if(this.stateManager.sePuedeAgregarAlCarrito()) {
			try{
				this.carrito.agregarProducto(tipo,producto);
		        } catch (IllegalArgumentException e) {
		        	System.out.println("Error al agregar producto: "+e.getMessage());
		        }
		}
		else{
		        System.out.println("No se puede agregar al carrito.");
		    
		}
	}
	
	public Double calcularTotal(TipoCarrito tipo) {
		return this.carrito.calcularTotal(tipo);
	}
	
	public void realizarPedidoMenu(Integer menu) {
		List<ProductoCafeteria> productos = this.cafeteria.realizarPedidoMenu(menu);
		
		for(int i=0;i<productos.size();i++) {
			this.agregarAlCarrito(TipoCarrito.CAFETERIA,productos.get(i));
		}
	}
	
	public void realizarPedido(String bebidaPedido, String principalPedido, String postrePedido) {
		List<ProductoCafeteria> productos = this.cafeteria.realizarPedido(bebidaPedido, principalPedido, postrePedido);
		
		for(int i=0;i<productos.size();i++) {
			this.agregarAlCarrito(TipoCarrito.CAFETERIA,productos.get(i));
		}
	}

	public PagoStrategy getMetodoPago() {
		return metodoPago;
	}
	
	public void setMetodoPago(PagoStrategy metodoPago) {
		this.metodoPago = metodoPago;
	}
	
	public Cliente getCliente() {
		return this.cliente;
	}
	
	public CarritoService getCarritoService() {
		return this.carrito;
	}

	public void setCarritoService(CarritoService carrito) {
		this.carrito = carrito;
	}
	public IkeaNotification getSistemaNotificacion() {
		return sistemaNotificacion;
	}
	public void setSistemaNotificacion(IkeaNotification sistemaNotificacion) {
		this.sistemaNotificacion = sistemaNotificacion;
	}
	public Ikea getIkea() {
		return this.ikea;
	}
	public void setIkea(Ikea ikea) {
		this.ikea = ikea;
	}
	public IkeaStateManager getStateManager() {
		return stateManager;
	}
	public void setStateManager(IkeaStateManager stateManager) {
		this.stateManager = stateManager;
	}
	public Almacen getAlmacen() {
		return this.almacen;
	}
	public void setAlmacen(Almacen almacen) {
		this.almacen= almacen;
	}
	public final CafeteriaFacade getCafeteria() {
		return cafeteria;
	}
	public final void setCafeteria(CafeteriaFacade cafeteria) {
		this.cafeteria = cafeteria;
	}
}
