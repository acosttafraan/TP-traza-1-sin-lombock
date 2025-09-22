package ar.utn.tp.traza1;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;


public class Provincia {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private String nombre;
    private Pais pais;
    private final Set<Localidad> localidades = new HashSet<>();


    public Provincia(String nombre, Pais pais) {
        this.id = SEQ.getAndIncrement();
        this.nombre = nombre;
        this.pais = pais;
        if (pais!=null) pais.addProvincia(this);
    }


    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Pais getPais() { return pais; }
    public Set<Localidad> getLocalidades() { return localidades; }
    public void addLocalidad(Localidad l){ localidades.add(l); }


    @Override public String toString(){
        return "Provincia{"+"id="+id+", nombre='"+nombre+'\''+", pais="+ (pais!=null?pais.getNombre():"-") +"}";
    }
}