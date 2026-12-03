package com.ikea.context;
import java.util.Scanner;

import com.ikea.abstractfactory.Producto;
import com.ikea.state.*;
import com.ikea.strategy.pago.BizumStrategy;
import com.ikea.strategy.pago.TarjetaStrategy;
import com.ikea.strategy.pago.TransferenciaStrategy;

public class Menu {
    private IkeaContext context;
    private Scanner scanner;
    private Boolean salir;

    public Menu(IkeaContext context) {
        this.context = context;
        this.scanner = new Scanner(System.in);
        this.salir = false;
    }
    
    public Boolean getSalir() {
		return salir;
	}

	public void setSalir(Boolean salir) {
		this.salir = salir;
	}

	public Scanner getScanner() {
		return scanner;
	}

	public IkeaContext getContext() {
		return context;
	}

	public void iniciar() {
		
        System.out.println("=================================");
        System.out.println("      BIENVENIDO A IKEA");
        System.out.println("=================================");

        while (!salir) {
            CompraState estado =context.getStateManager().getStateActual();
            
            System.out.println("\n---------------------------------"); 
            System.out.println("Estado actual: " + estado.getNombreSencillo()); 
            System.out.println("---------------------------------");

            estado.mostrarMenu();

            int opcion = leerEntero();

            estado.procesarOpcion(opcion, this);
        }

        System.out.println("Gracias por visitar IKEA.");
    }
	
	public void salir() {
		this.setSalir(true);	
	}
	
    public int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.println("Introduce un número válido");
            scanner.next();
        }
        
        return scanner.nextInt();
    }

    public void montarProductos() {
        if (context.getCarritoService().getCarrito(TipoCarrito.ARTICULOS).estaVacio()) {
            System.out.println("No hay productos para montar");
            return;
        }

        System.out.println("\n===== MONTAJE DE PRODUCTOS =====");

        for (Producto p : context.getCarritoService().getCarrito(TipoCarrito.ARTICULOS).getProductos()) {

            if (p.getMontajeFacade() != null) {
                System.out.println("\nMontando: " + p);

                p.getMontajeFacade().imprimirInstrucciones();

            } else {
                System.out.println("\nEl producto " + p + " no requiere montaje");
            }
        }

        System.out.println("\nMontaje finalizado");
    }
}