package com.ikea.abstractfactory;

public class RandomizadorSilla extends RandomizadorMobiliario {
    public static TypeSilla randomTipoSilla() {
    		TypeSilla[] values =TypeSilla.values();
        return values[random.nextInt(values.length)];
    }
}
