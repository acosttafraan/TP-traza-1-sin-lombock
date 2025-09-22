package ar.utn.tp.traza1;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class Pais {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private String nombre;
    private final Set<Provincia> provincias = new HashSet<>();


    public Pais(String nombre) {
        this.id = SEQ.getAndIncrement();
        this.nombre = nombre;
    }


    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Set<Provincia> getProvincias() { return provincias; }
    public void addProvincia(Provincia p){ provincias.add(p); }


    @Override public String toString(){
        return "Pais{"+"id="+id+", nombre='"+nombre+'\''+"}";
    }
}