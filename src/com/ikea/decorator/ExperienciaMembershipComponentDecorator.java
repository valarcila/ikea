package com.ikea.decorator;

public class ExperienciaMembershipComponentDecorator extends AbstractMembershipComponentDecorator {
	public static final Double DEF_DESCUENTO= 0.0;
	public static final Boolean DEF_PRIORIDAD= false;
	public static final Double RESTA_PROB_PERDERSE= 0.15;
	
	public ExperienciaMembershipComponentDecorator(MembershipComponent componente) {
		super(DEF_DESCUENTO,DEF_PRIORIDAD,RESTA_PROB_PERDERSE,componente);
	}
}
