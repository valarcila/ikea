package com.ikea.abstractfactory;

public class RandomizadorMesa extends RandomizadorMobiliario{
    public static TypeMesa randomTipoMesa() {
    		TypeMesa[] values =TypeMesa.values();
        return values[random.nextInt(values.length)];
    }
}
