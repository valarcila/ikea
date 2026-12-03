package com.ikea.decorator;

public class TesteoDecorator extends AbstractMembershipComponentDecorator {
	public static final Double DEF_DESCUENTO= 10.0;
	public static final Boolean DEF_PRIORIDAD= true;
	public static final Double DEF_PROB_PERDERSE= 1.0;
	
	
	public TesteoDecorator(MembershipComponent componente) {
		super(DEF_DESCUENTO,DEF_PRIORIDAD,DEF_PROB_PERDERSE,componente);
	}

}
