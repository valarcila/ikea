package com.ikea.decorator;

public class SinMembershipComponent implements MembershipComponentBase {
	public static final Double DEF_DESCUENTO = 0.0;
	public static final Boolean DEF_PRIORIDAD = false;
	public static final Double DEF_PROB_PERDERSE = 0.3;
	
	@Override
	public Double getDescuento() {
		return DEF_DESCUENTO;
	}

	@Override
	public Boolean getPrioridad() {
		return DEF_PRIORIDAD;
	}

	@Override
	public Double getProbabilidadDePerderse() {
		return DEF_PROB_PERDERSE;
	}
}
