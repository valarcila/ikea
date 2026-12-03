package com.ikea.abstractfactory;

public enum TypeLampara implements TypeProducto{
	INCASDESCENTE("incasdescente"), FLUORESCENTE("fluorescente"), LED("LED"), HALOGENA("halógena"), 
	HID("HID"), DE_DESCARGA("de descarga"), DE_INDUCCION("de inducción"), FIBRA_OPTICA("fibra óptica"), 
	FILAMENTO_DE_CARBON("filamento de carbón"), DE_SAL("de sal");

	private String lampara;
	
	TypeLampara(String lampara) {
		this.lampara=lampara;
	}

	@Override
	public String descripcionTipo() {
		return lampara;
	}
}
