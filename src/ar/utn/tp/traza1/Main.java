package ar.utn.tp.traza1;


import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        EmpresaRepository repo = new EmpresaRepository();


        Pais argentina = new Pais("Argentina");
        Provincia bsas = new Provincia("Buenos Aires", argentina);
        Localidad caba = new Localidad("CABA", bsas);
        Domicilio domCaba = new Domicilio("Av. Corrientes", "1000", caba);


        Localidad laplata = new Localidad("La Plata", bsas);
        Domicilio domLaPlata = new Domicilio("Calle 50", "1234", laplata);


        Provincia cordoba = new Provincia("Córdoba", argentina);
        Localidad cbaCapital = new Localidad("Córdoba Capital", cordoba);
        Domicilio domCbaCapital = new Domicilio("Av. Colon", "200", cbaCapital);
        Localidad carlospaz = new Localidad("Villa Carlos Paz", cordoba);
        Domicilio domCarlosPaz = new Domicilio("Av. San Martin", "500", carlospaz);


        Sucursal s1 = new Sucursal("Sucursal1", domCaba);
        Sucursal s2 = new Sucursal("Sucursal2", domLaPlata);
        Sucursal s3 = new Sucursal("Sucursal3", domCbaCapital);
        Sucursal s4 = new Sucursal("Sucursal4", domCarlosPaz);


        Empresa empresa1 = new Empresa("Empresa1", "20-11111111-9");
        empresa1.addSucursal(s1);
        empresa1.addSucursal(s2);


        Empresa empresa2 = new Empresa("Empresa2", "30-22222222-1");
        empresa2.addSucursal(s3);
        empresa2.addSucursal(s4);


        repo.save(empresa1);
        repo.save(empresa2);

        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n--- MENÚ: Operaciones sobre Empresas ---");
            System.out.println("1) Mostrar todas las empresas");
            System.out.println("2) Buscar empresa por ID");
            System.out.println("3) Buscar empresa por nombre");
            System.out.println("4) Actualizar CUIL de una empresa por ID");
            System.out.println("5) Eliminar empresa por ID");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String opt = sc.nextLine().trim();
            try{
                switch(opt){
                    case "1":
                        System.out.println("\nListado de empresas:");
                        for(Empresa e: repo.findAll()) System.out.println(e);
                        break;
                    case "2":
                        System.out.print("Ingrese ID: ");
                        int idBuscar = Integer.parseInt(sc.nextLine());
                        Empresa encontrado = repo.findById(idBuscar);
                        if (encontrado!=null) System.out.println("Encontrado: "+encontrado);
                        else System.out.println("No existe empresa con ID " + idBuscar);
                        break;
                    case "3":
                        System.out.print("Ingrese nombre: ");
                        String nombre = sc.nextLine();
                        Empresa porNombre = repo.findByName(nombre);
                        if (porNombre!=null) System.out.println("Encontrado: "+porNombre);
                        else System.out.println("No existe empresa con nombre '"+nombre+"'");
                        break;
                    case "4":
                        System.out.print("Ingrese ID de la empresa a modificar: ");
                        int idMod = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese nuevo CUIL: ");
                        String nuevoCuil = sc.nextLine();
                        boolean ok = repo.updateCuilById(idMod, nuevoCuil);
                        System.out.println(ok?"CUIL actualizado":"No se pudo actualizar (ID no encontrado)");
                        break;
                    case "5":
                        System.out.print("Ingrese ID de la empresa a eliminar: ");
                        int idDel = Integer.parseInt(sc.nextLine());
                        boolean borrado = repo.deleteById(idDel);
                        System.out.println(borrado?"Empresa eliminada":"No existe empresa con ese ID");
                        break;
                    case "0":
                        System.out.println("Saliendo..."); sc.close(); return;
                    default:
                        System.out.println("Opción inválida");
                }
            }catch(NumberFormatException ex){ System.out.println("Entrada inválida. Ingrese un número cuando corresponda."); }
        }
    }
}