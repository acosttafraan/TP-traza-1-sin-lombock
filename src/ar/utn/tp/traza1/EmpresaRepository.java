package ar.utn.tp.traza1;

import java.util.HashSet;
import java.util.Set;


public class EmpresaRepository {
    private final Set<Empresa> empresas = new HashSet<>();


    public void save(Empresa e){ empresas.add(e); }
    public Set<Empresa> findAll(){ return empresas; }
    public Empresa findById(int id){
        for(Empresa e: empresas) if (e.getId()==id) return e;
        return null;
    }
    public Empresa findByName(String nombre){
        for(Empresa e: empresas) if (e.getNombre().equalsIgnoreCase(nombre)) return e;
        return null;
    }
    public boolean updateCuilById(int id, String nuevoCuil){
        Empresa e = findById(id);
        if (e==null) return false;
        e.setCuil(nuevoCuil); return true;
    }
    public boolean deleteById(int id){
        Empresa e = findById(id);
        if (e==null) return false;
        return empresas.remove(e);
    }
}