package com.ikea.abstractfactory;

public class RandomizadorDecoracion extends RandomizadorProductoGeneral {
	public static TypeTamanio randomTamanio() {
		TypeTamanio[] values =TypeTamanio.values();
        return values[random.nextInt(values.length)];
    }
}
