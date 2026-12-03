package com.ikea.adapter.ticket;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

import com.ikea.abstractfactory.Producto;
import com.ikea.context.IkeaContext;
import com.ikea.context.TipoCarrito;
import com.ikea.observer.Persona;

public class CsvTicketAdapter implements TicketOutputService {
	public static final String FILE_NAME = "\\files\\ticket.csv";
	
	@Override
	public void guardar(IkeaContext context, Persona encargado) {
		File currentDir = new File(System.getProperty ("user.dir"));
		
		try {
			File fileToWrite = new File(currentDir.getCanonicalPath() + CsvTicketAdapter.FILE_NAME);
			
			fileToWrite.getParentFile().mkdirs();
		
			boolean exists = fileToWrite.exists();
			
			FileWriter fileWriter = new FileWriter(fileToWrite, exists);
			BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
			
			if (!exists) {
				bufferedWriter.write("fecha;producto;precio;total\n");
			}
			
			for (int i = 0; i < context.getCarritoService().getCarrito(TipoCarrito.ARTICULOS).getProductos().size(); i++) {
				Producto producto = context.getCarritoService().getCarrito(TipoCarrito.ARTICULOS).getProductos().get(i);
				bufferedWriter.write(LocalDate.now() + ";" + 
										producto.getCategoria() + ";" + 
										String.format("%.2f", producto.getPrecio()) + ";" +
										String.format("%.2f", context.calcularTotal(TipoCarrito.ARTICULOS)) + "\n");
			}
			
			bufferedWriter.flush();
			bufferedWriter.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
}
