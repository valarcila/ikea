package com.ikea.adapter.ticket;

import com.ikea.context.IkeaContext;
import com.ikea.observer.Persona;

public interface TicketOutputService {
	public void guardar(IkeaContext context, Persona encargado);
}
