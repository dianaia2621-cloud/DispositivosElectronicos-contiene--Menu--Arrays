package programaprincipal;

import java.util.Scanner;
import gestion.Dispositivo;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dispositivo[] nombre1 = new Dispositivo[25];
        int contador = 0;
        boolean salir = false;
    }
        do {
            System.out.println("\nMENÚ");
            System.out.println("1. Añadir un nuevo dispositivo");
            System.out.println("2. Mostrar dispositivos eficientes");
            System.out.println("3. Ordenar por precio descendente");
            System.out.println("4. Actualizar precio del dispositivo");
            System.out.println("5. Eliminar dispositivo");
            System.out.println("6. Mostrar todos los dispositivos");
            System.out.println("7. Salir");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    if (contador >= 25) {
                        System.out.println("No se pueden añadir más dispositivos.");
                        break;
                    }

                    System.out.print("Introduce el nombre del dispositivo: ");
                    String nombre = sc.nextLine();

                    boolean existe = false;
                    for (int i = 0; i < contador; i++) {
                        if (nombre1[i].getNombre().equalsIgnoreCase(nombre)) {
                            existe = true;
                            break;
                        }
                    }

                    if (existe) {
                        System.out.println("Ya existe un dispositivo con ese nombre.");
                        break;
                    }

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Consumo: ");
                    int consumo = sc.nextInt();
                    System.out.print("Peso: ");
                    double peso = sc.nextDouble();

                    nombre1[contador++] = new Dispositivo(nombre, tipo, precio, consumo, peso);
                    System.out.println("Dispositivo añadido correctamente.");
                    break;

                case 2:
                    System.out.println("Dispositivos eficientes:");
                    for (int i = 0; i < contador; i++) {
                        if (nombre1[i].esEficiente()) {
                            System.out.println(nombre1[i]);
                        }
                    }
                    break;

                case 3:
                    for (int i = 0; i < contador - 1; i++) {
                        for (int j = i + 1; j < contador; j++) {
                            if (nombre1[i].getPrecio() < nombre1[j].getPrecio()) {
                                Dispositivo temp = nombre1[i];
                                nombre1[i] = nombre1[j];
                                nombre1[j] = temp;
                            }
                        }
                    }
                    System.out.println("Dispositivos ordenados por precio descendente:");
                    for (int i = 0; i < contador; i++) {
                        System.out.println(nombre1[i]);
                    }
                    break;

                case 4:
                    System.out.print("Nombre del dispositivo a actualizar: ");
                    String nombreActualizar = sc.nextLine();
                    boolean actualizado = false;
                    for (int i = 0; i < contador; i++) {
                        if (nombre1[i].getNombre().equalsIgnoreCase(nombreActualizar)) {
                            System.out.print("Nuevo precio: ");
                            double nuevoPrecio = sc.nextDouble();
                            nombre1[i].setPrecio(nuevoPrecio);
                            System.out.println("Precio actualizado.");
                            actualizado = true;
                            break;
                        }
                    }
                    if (!actualizado) {
                        System.out.println("Dispositivo no encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Nombre del dispositivo a eliminar: ");
                    String nombreEliminar = sc.nextLine();
                    boolean eliminado = false;
                    for (int i = 0; i < contador; i++) {
                        if (nombre1[i].getNombre().equalsIgnoreCase(nombreEliminar)) {
                            for (int j = i; j < contador - 1; j++) {
                                nombre1[j] = nombre1[j + 1];
                            }
                            nombre1[--contador] = null;
                            System.out.println("Dispositivo eliminado.");
                            eliminado = true;
                            break;
                        }
                    }
                    if (!eliminado) {
                        System.out.println("Dispositivo no encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Todos los dispositivos:");
                    for (int i = 0; i < contador; i++) {
                        System.out.println(nombre1[i]);
                    }
                    break;

                case 7:
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (!salir);

        sc.close();
    }
}

