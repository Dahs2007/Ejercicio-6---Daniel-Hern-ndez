import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CatalogController catalogo = new CatalogController();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("1. Mostrar dispositivos");
            System.out.println("2. Buscar por nombre");
            System.out.println("3. Ordenar por consumo ascendente");
            System.out.println("4. Medir/Registrar dispositivo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                for (Dispositivo d : catalogo.getLista()) {
                    System.out.println(d.mostrarInfo());
                }
            } else if (opcion == 2) {
                System.out.print("Ingrese nombre del dispositivo: ");
                String nombre = sc.nextLine();
                Dispositivo encontrado = catalogo.buscarPorNombre(nombre);
                if (encontrado != null) {
                    System.out.println(encontrado.mostrarInfo());
                } else {
                    System.out.println("No encontrado.");
                }
            } else if (opcion == 3) {
                catalogo.ordenarAsc();
                System.out.println("Lista ordenada ascendentemente por consumo.");
            } else if (opcion == 4) {
                System.out.print("Ingrese nombre del dispositivo: ");
                String nombre = sc.nextLine();
                Dispositivo d = catalogo.buscarPorNombre(nombre);
                if (d instanceof Medible) System.out.println("Medición: " + ((Medible) d).medir());
                if (d instanceof Registrable) System.out.println(((Registrable) d).registrar());
                if (!(d instanceof Medible) && !(d instanceof Registrable)) System.out.println("No se puede medir ni registrar este dispositivo.");
            } else if (opcion == 5) {
                System.out.println("Saliendo...");
            }
        }
    }
}


