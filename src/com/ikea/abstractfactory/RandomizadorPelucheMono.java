package com.ikea.abstractfactory;

public class RandomizadorPelucheMono extends RandomizadorDecoracion{
    public static TypePelucheMono randomTipoPelucheMono() {
    		TypePelucheMono[] values =TypePelucheMono.values();
        return values[random.nextInt(values.length)];
    }

    public static Boolean randomComplementos() {
        return random.nextBoolean();
    }
    
}
