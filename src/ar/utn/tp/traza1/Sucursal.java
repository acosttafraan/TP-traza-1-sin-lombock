package ar.utn.tp.traza1;

import java.util.concurrent.atomic.AtomicInteger;


public class Sucursal {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private String nombre;
    private Domicilio domicilio;


    public Sucursal(String nombre, Domicilio domicilio){
        this.id = SEQ.getAndIncrement();
        this.nombre = nombre;
        this.domicilio = domicilio;
    }


    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public Domicilio getDomicilio(){ return domicilio; }
    public void setDomicilio(Domicilio d){ this.domicilio = d; }


    @Override public String toString(){
        return "Sucursal{"+"id="+id+", nombre='"+nombre+'\''+", domicilio="+ (domicilio!=null?domicilio.toString():"-") +"}";
    }
}