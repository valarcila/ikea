package com.ikea.abstractfactory;

import java.util.Random;

public class RandomizadorProductoGeneral {
	protected static Random random = new Random();
	
	public static Double randomPrecio(Double min,Double max) {
        return random.nextDouble(max - min + 1)+min;
    }

}
