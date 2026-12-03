package com.ikea.state;
import com.ikea.context.*;

public class IkeaStateManager {
	private IkeaContext ikeaContext;
	private CompraState stateActual;
	
	private final IniciadaState iniciadaState;
	private final EscogiendoState escogiendoState;
	private final CompraConfirmadaState compraConfirmadaState;
	private final PagoRealizadoState pagoRealizadoState;
	private final RechazadoState rechazadoState;
	private final FinalizadaState finalizadaState;
	private final PerdidoState perdidoState;
	private final CafeteriaState cafeteriaState;
	
	public IkeaStateManager(IkeaContext ikeaContext) {
		this.ikeaContext = ikeaContext;
		
		this.iniciadaState = new IniciadaState(this);
		this.escogiendoState = new EscogiendoState(this);
		this.compraConfirmadaState = new CompraConfirmadaState(this);
		this.pagoRealizadoState = new PagoRealizadoState(this);
		this.rechazadoState = new RechazadoState(this);
		this.finalizadaState = new FinalizadaState(this);
		this.perdidoState = new PerdidoState(this);
		this.cafeteriaState = new CafeteriaState();
		
		this.stateActual = iniciadaState;
	}
	
	public void procesar() {
		this.stateActual.procesar();
	}
	
	public Boolean sePuedePagar() {
		return this.stateActual.sePuedePagar();
	}
	
	public Boolean sePuedeAgregarAlCarrito() {
		return this.stateActual.sePuedeAgregarAlCarrito();
	}
	
	public Double calcularNumeroRandom() {
		return Math.round(Math.random() * 100.0) / 100.0;
	}

	public final CompraState getStateActual() {
		return stateActual;
	}

	public final void setStateActual(CompraState stateActual) {
		this.stateActual = stateActual;
	}

	public final IkeaContext getIkeaContext() {
		return ikeaContext;
	}

	public final void setIkeaContext(IkeaContext ikeaContext) {
		this.ikeaContext = ikeaContext;
	}

	public final IniciadaState getIniciadaState() {
		return this.iniciadaState;
	}

	public final EscogiendoState getEscogiendoState() {
		return this.escogiendoState;
	}

	public final CompraConfirmadaState getCompraConfirmadaState() {
		return this.compraConfirmadaState;
	}

	public final PagoRealizadoState getPagoRealizadoState() {
		return this.pagoRealizadoState;
	}

	public final RechazadoState getRechazadoState() {
		return this.rechazadoState;
	}

	public final FinalizadaState getFinalizadaState() {
		return this.finalizadaState;
	}

	public final PerdidoState getPerdidoState() {
		return this.perdidoState;
	}	
	
	public final CafeteriaState getCafeteriaState() {
		return this.cafeteriaState;
	}
}
