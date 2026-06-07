import java.util.Scanner;

public class Actividad1 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        Arbol empresa = new Arbol("Empresa");

        empresa.agregarCarpeta("Empresa", "Documentos");
        empresa.agregarCarpeta("Empresa", "Recursos Humanos");
        empresa.agregarCarpeta("Empresa", "Tecnologia");

        empresa.agregarCarpeta("Documentos", "Informes");
        empresa.agregarCarpeta("Documentos", "Contratos");
        empresa.agregarCarpeta("Documentos", "Manuales");

        empresa.agregarCarpeta("Recursos Humanos", "Hojas de vida");
        empresa.agregarCarpeta("Recursos Humanos", "Nomina");

        empresa.agregarCarpeta("Tecnologia", "Soporte");
        empresa.agregarCarpeta("Tecnologia", "Inventario");
        empresa.agregarCarpeta("Tecnologia", "Seguridad");

        int op;

        do {

            System.out.println("\n--- MENU ---");
            System.out.println("1. Mostrar estructura");
            System.out.println("2. Buscar carpeta");
            System.out.println("3. Contar carpetas");
            System.out.println("4. Contar carpetas finales");
            System.out.println("5. Agregar carpeta");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            op = leer.nextInt();
            leer.nextLine();

            switch (op) {

                case 1:
                    empresa.mostrar(empresa.getRaiz(), 0);
                    break;

                case 2:

                    System.out.print("Nombre de la carpeta: ");
                    String nombre = leer.nextLine();

                    Nodo encontrado =
                            empresa.buscar(empresa.getRaiz(), nombre);

                    if (encontrado == null) {
                        System.out.println("No se encontro la carpeta.");
                    } else {
                        System.out.println("Carpeta encontrada.");
                    }

                    break;

                case 3:

                    System.out.println("Total de carpetas: "
                            + empresa.contarCarpetas(empresa.getRaiz()));

                    break;

                case 4:

                    System.out.println("Carpetas finales: "
                            + empresa.contarFinales(empresa.getRaiz()));

                    break;

                case 5:

                    System.out.print("Carpeta padre: ");
                    String padre = leer.nextLine();

                    System.out.print("Nueva carpeta: ");
                    String nueva = leer.nextLine();

                    empresa.agregarCarpeta(padre, nueva);

                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (op != 0);

        leer.close();
    }
}