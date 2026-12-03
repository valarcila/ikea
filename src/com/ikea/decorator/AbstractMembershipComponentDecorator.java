package com.ikea.decorator;

public abstract class AbstractMembershipComponentDecorator implements MembershipComponentDecorator{
	public static final Double DESCUENTO_MAX = 100.0;
	public static final Double PERDERSE_MIN = 0.0;
	
	private MembershipComponent componente;
	private Double descuento;
	private Boolean prioridad;
	private Double probPerderse;
	
	public AbstractMembershipComponentDecorator(Double descuento,Boolean prioridad,Double probPerderse,MembershipComponent componente) {
		this.componente=componente;
		
		this.descuento=descuento;
		this.prioridad=prioridad;
		this.probPerderse=probPerderse;
	}

	@Override
	public MembershipComponent getMembershipComponent() {
		return this.componente;
	}

	@Override
	public Double getDescuento() {
		return Math.min(this.getMembershipComponent().getDescuento() + this.descuento,DESCUENTO_MAX);
	}

	@Override
	public Boolean getPrioridad() {
		return this.prioridad || this.getMembershipComponent().getPrioridad();
	}

	@Override
	public Double getProbabilidadDePerderse() {
		return Math.max(this.getMembershipComponent().getProbabilidadDePerderse() - this.probPerderse,PERDERSE_MIN);
	}
}
