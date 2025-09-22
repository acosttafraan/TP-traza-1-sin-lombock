package ar.utn.tp.traza1;

import java.util.concurrent.atomic.AtomicInteger;


public class Domicilio {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private String calle;
    private String numero;
    private Localidad localidad;


    public Domicilio(String calle, String numero, Localidad localidad){
        this.id = SEQ.getAndIncrement();
        this.calle = calle;
        this.numero = numero;
        this.localidad = localidad;
        if (localidad!=null) localidad.addDomicilio(this);
    }


    public int getId(){ return id; }
    public String getCalle(){ return calle; }
    public void setCalle(String calle){ this.calle = calle; }
    public String getNumero(){ return numero; }
    public void setNumero(String numero){ this.numero = numero; }
    public Localidad getLocalidad(){ return localidad; }


    @Override public String toString(){
        return "Domicilio{"+"id="+id+", calle='"+calle+'\''+", numero='"+numero+'\''+", localidad="+ (localidad!=null?localidad.getNombre():"-") +"}";
    }
}