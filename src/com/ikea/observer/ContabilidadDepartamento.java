package com.ikea.observer;

import com.ikea.adapter.ticket.CsvTicketAdapter;
import com.ikea.adapter.ticket.TicketOutputService;
import com.ikea.adapter.ticket.TxtTicketAdapter;
import com.ikea.context.IkeaContext;
import com.ikea.state.FinalizadaState;

public class ContabilidadDepartamento implements PullPushObserver {
	public static final String NOMBRE_ENC_DEFAULT = "Jorge";
	public static final String APELLIDO_ENC_DEFAULT = "López";
	public static final String EMAIL_ENC_DEFAULT = "jl@ikea.com";
	public static final String TELEFONO_ENC_DEFAULT = "633416436";
	
	private Persona encargado;
	
	public ContabilidadDepartamento() {
		this(ContabilidadDepartamento.NOMBRE_ENC_DEFAULT, 
				ContabilidadDepartamento.APELLIDO_ENC_DEFAULT, 
				ContabilidadDepartamento.EMAIL_ENC_DEFAULT,
				ContabilidadDepartamento.TELEFONO_ENC_DEFAULT);
	}
	
	public ContabilidadDepartamento(String nombre, String apellido, String email, String telefono) {
		this.encargado = new Persona(nombre, apellido, email, telefono);
	}

	public final Persona getEncargado() {
		return encargado;
	}

	public final void setEncargado(Persona encargado) {
		this.encargado = encargado;
	}

	private void guardarTicket(IkeaContext contexto) {
		TicketOutputService txtService = new TxtTicketAdapter();
		TicketOutputService csvService = new CsvTicketAdapter();
		
		txtService.guardar(contexto, encargado);
		csvService.guardar(contexto, encargado);
	}
	
	@Override
	public void update(PullPushObservable observable, Object object) {
		// System.out.println("Contabilidad");
		
		if (observable instanceof IkeaNotification) {
			IkeaNotification notification = (IkeaNotification) observable;
			IkeaContext context = notification.getContext();
			
			if (context.getStateManager() == null) {
				return;
			} else if (context.getStateManager().getStateActual() instanceof FinalizadaState) {
				guardarTicket(context);
			}
		}
	}
}
