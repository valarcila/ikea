package com.ikea.observer;

import com.ikea.decorator.MembershipComponent;
import com.ikea.decorator.SinMembershipComponent;

public class Cliente extends Persona implements PullPushObserver {
    private MembershipComponent membresia;
 
    public Cliente(String nombre, String apellido, String email, String telefono) {
        super(nombre, apellido, email, telefono);
        this.membresia = new SinMembershipComponent();
    }

    public MembershipComponent getMembresia() {
        return membresia;
    }

    public void setMembresia(MembershipComponent membresia) {
        this.membresia = membresia;
    }
    
    @Override
    public void update(PullPushObservable observable, Object object) {
        if (object instanceof String) {
        	System.out.println(super.toString() + ": " + object);
        }
    }
}
