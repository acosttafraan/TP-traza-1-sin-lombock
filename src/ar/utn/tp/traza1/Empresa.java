package ar.utn.tp.traza1;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;


public class Empresa {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private String nombre;
    private String cuil;
    private final Set<Sucursal> sucursales = new HashSet<>();


    public Empresa(String nombre, String cuil){
        this.id = SEQ.getAndIncrement();
        this.nombre = nombre;
        this.cuil = cuil;
    }


    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public String getCuil(){ return cuil; }
    public void setCuil(String cuil){ this.cuil = cuil; }
    public Set<Sucursal> getSucursales(){ return sucursales; }
    public void addSucursal(Sucursal s){ sucursales.add(s); }
    public void removeSucursal(Sucursal s){ sucursales.remove(s); }


    @Override public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Empresa{id=").append(id).append(", nombre='").append(nombre).append('\'')
                .append(", cuil='").append(cuil).append('\'')
                .append(", sucursales=[");
        boolean first=true;
        for(Sucursal s: sucursales){ if(!first) sb.append(", "); sb.append(s.getNombre()+"(id="+s.getId()+")"); first=false; }
        sb.append("]}");
        return sb.toString();
    }


    @Override public boolean equals(Object o){
        if (this==o) return true;
        if (!(o instanceof Empresa)) return false;
        Empresa e = (Empresa)o;
        return id==e.id;
    }
    @Override public int hashCode(){ return Objects.hash(id); }
}