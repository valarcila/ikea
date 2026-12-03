package com.ikea.abstractfactory;

public class RandomizadorLampara extends RandomizadorDecoracion{
    public static TypeLampara randomTipoLampara() {
    		TypeLampara[] values =TypeLampara.values();
        return values[random.nextInt(values.length)];
    }
    
	public static Integer randomAltura(Integer min,Integer max) {
        return random.nextInt(max - min + 1)+min;
    }
}
