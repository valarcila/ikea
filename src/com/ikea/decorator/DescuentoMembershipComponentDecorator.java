package com.ikea.decorator;

public class DescuentoMembershipComponentDecorator extends AbstractMembershipComponentDecorator {
	public static final Double DEF_DESCUENTO= 20.0;
	public static final Boolean DEF_PRIORIDAD= false;
	public static final Double RESTA_PROB_PERDERSE= 0.0;
	
	public DescuentoMembershipComponentDecorator(MembershipComponent componente) {
		super(DEF_DESCUENTO,DEF_PRIORIDAD,RESTA_PROB_PERDERSE,componente);
	}
}
