package com.ikea.facade.producto;

import com.ikea.abstractfactory.Lampara;
import com.ikea.abstractfactory.TypeLampara;
import com.ikea.abstractfactory.TypeTamanio;

public class LamparaMontajeFacade extends MontajeFacadeBase{
	private Lampara lampara;

	public LamparaMontajeFacade(Lampara lampara) {
		this.lampara=lampara;
	}
	
	@Override
    public void ejecutarPasosEspecificos() {
        prepararComponentes();
        instalarSoporte();
        instalarBombilla();
        fijarEstructura();
        conectarCableado();
        verificarVoltaje();
        probarEncendido();
    }

	@Override
	public String getNombreProducto() {
		return lampara.getCategoria();
	}

	@Override
	public void imprimirValoresProducto() {
        System.out.println("Tipo iluminacion: " + lampara.getTipo().descripcionTipo());
        System.out.println("Color estructura: " + lampara.getColor());
        System.out.println("Tamaño: " + lampara.getTam().getTamanio());
        System.out.println("Altura: " + lampara.getAltura() + " cm");
        System.out.println("Precio: " + String.format("%.2f", lampara.getPrecio()) + " euros");
	}

	private void prepararComponentes() {
        System.out.println("\n1. Extraer componentes");
    }

	private void instalarSoporte() {
        if (lampara.getAltura() > 120) {
            System.out.println("2. Instalar soporte reforzado");
        }
        else {
            System.out.println("2. Instalar soporte estandar");
        }
    }

	private void instalarBombilla() {
        switch ((TypeLampara) lampara.getTipo()) {
            case LED:
                System.out.println("3. Instalar modulo LED");
                break;
            case HALOGENA:
                System.out.println("3. Instalar bombilla halogena");
                break;
            case FLUORESCENTE:
                System.out.println("3. Instalar tubo fluorescente");
                break;
            case INCASDESCENTE:
                System.out.println("3. Instalar bombilla incandescente");
                break;
            default:
                System.out.println("3. Instalar bombilla");
        }
    }

	private void fijarEstructura() {
        if (lampara.getTam()== TypeTamanio.GRANDE) {
            System.out.println("4. Requiere fijacion doble");
        }
        else {
            System.out.println("4. Requiere fijacion simple");
        }
    }

	private void conectarCableado() {
        System.out.println("5. Conectar cableado");
    }

	private void verificarVoltaje() {
        System.out.println("6. Verificar voltaje");
    }

	private void probarEncendido() {
        System.out.println("7. Realizar prueba de encendido");
    }
}
