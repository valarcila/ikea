package com.ikea.abstractfactory;

public class RandomizadorMobiliario extends RandomizadorProductoGeneral{
	public static Integer randomPatas(Integer min, Integer max) {
		return random.nextInt(max - min + 1)+ min;
	}
}
