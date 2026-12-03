package com.ikea.adapter.ticket;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

import com.ikea.abstractfactory.Producto;
import com.ikea.context.IkeaContext;
import com.ikea.context.TipoCarrito;
import com.ikea.observer.Persona;

public class TxtTicketAdapter implements TicketOutputService {

	// ticket
	public static final String FILE_NAME = "\\files\\ticket.txt";
	
	@Override
	public void guardar(IkeaContext context, Persona encargado) {
		File currentDir = new File(System.getProperty ("user.dir"));
		
		try {
			// System.out.println(currentDir.getCanonicalPath());
			File fileToWrite = new File(currentDir.getCanonicalPath() + TxtTicketAdapter.FILE_NAME);
			// System.out.println(fileToWrite.getName());
			
			// crear carpeta si no existe
			fileToWrite.getParentFile().mkdirs();
			
			// fileToWrite.exists() = true ó false
			FileWriter fileWriter = new FileWriter(fileToWrite, false);
			BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
			
			bufferedWriter.write("\n===== TICKET =====\n");
			bufferedWriter.write("\nFecha: " + LocalDate.now() + "\n");
			bufferedWriter.write("\nHora: " + LocalTime.now() + "\n");
			bufferedWriter.write("\nCliente: " + context.getCliente() + "\n");
			bufferedWriter.write("\nProductos:\n");
			
			for (int i = 0; i < context.getCarritoService().getCarrito(TipoCarrito.ARTICULOS).getProductos().size(); i++) {
				Producto producto = context.getCarritoService().getCarrito(TipoCarrito.ARTICULOS).getProductos().get(i);
				bufferedWriter.write(" - " + producto.getCategoria() + ": " + String.format("%.2f", producto.getPrecio()) + " euros\n");
			}

			bufferedWriter.write("\nTotal: " + String.format("%.2f", context.calcularTotal(TipoCarrito.ARTICULOS)) + " euros" + "\n");
			bufferedWriter.write("\nEncargado: " + encargado + "\n");
			bufferedWriter.write("\nMUCHAS GRACIAS POR CONFIAR EN IKEA" + "\n");
			
			bufferedWriter.flush();
			bufferedWriter.close();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
}
