package ar.utn.tp.traza1;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;


public class Localidad {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private String nombre;
    private Provincia provincia;
    private final Set<Domicilio> domicilios = new HashSet<>();


    public Localidad(String nombre, Provincia provincia){
        this.id = SEQ.getAndIncrement();
        this.nombre = nombre;
        this.provincia = provincia;
        if (provincia!=null) provincia.addLocalidad(this);
    }


    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public Provincia getProvincia(){ return provincia; }
    public Set<Domicilio> getDomicilios(){ return domicilios; }
    public void addDomicilio(Domicilio d){ domicilios.add(d); }


    @Override public String toString(){
        return "Localidad{"+"id="+id+", nombre='"+nombre+'\''+", provincia="+ (provincia!=null?provincia.getNombre():"-") +"}";
    }
}