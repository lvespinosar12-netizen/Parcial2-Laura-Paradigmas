package co.edu.poli.Parcial2.Vista;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

import co.edu.poli.Parcial2.Modelo.Director;
import co.edu.poli.Parcial2.Modelo.Produccion;
import co.edu.poli.Parcial2.Modelo.Pelicula;
import co.edu.poli.Parcial2.Modelo.Serie;


public class Principal {

	private static Produccion[] producciones = new Produccion[10];
    private static int contador = 0;
    private static Scanner teclado = new Scanner(System.in);

    private static final Director directorPelicula = new Director(1, "Director Genérico", "Colombia");
    private static final Director directorSerie = new Director(2, "Director Genérico", "México");

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int opcion;
        do {
            System.out.println();
            System.out.println("MENÚ DE PRODUCCIONES");
            System.out.println("1. Crear película");
            System.out.println("2. Crear serie");
            System.out.println("3. Listar todas las producciones");
            System.out.println("4. Buscar producción");
            System.out.println("5. Modificar Producción");
            System.out.println("6. Eliminar producción");
            System.out.println("7. Guardar en archivo");
            System.out.println("8. Leer archivo");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1 -> crearPelicula();
                case 2 -> crearSerie();
                case 3 -> mostrarProducciones();
                case 4 -> buscarYMostrar();
                case 5 -> modificarProduccion();
                case 6 -> eliminarProduccion();
                case 7 -> guardarArchivo();
                case 8 -> leerArchivo();
                case 9 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 9);
    }

    public static void agregarProduccion(Produccion p) {
        if (contador < producciones.length) {
            producciones[contador++] = p;
            System.out.println("Producción agregada: " + p.getTitulo());
        } else {
            System.out.println("No hay espacio disponible.");
        }
    }

    public static void mostrarProducciones() {
        if (contador == 0) {
            System.out.println("No hay producciones registradas.");
            return;
        }
        System.out.println("Lista de Producciones:");
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + producciones[i]);
        }
    }

    public static Produccion buscarProduccion(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (producciones[i].getCodigo().equalsIgnoreCase(codigo)) {
                return producciones[i];
            }
        }
        return null;
    }

    public static void buscarYMostrar() {
        System.out.print("Ingrese el código: ");
        String codigo = teclado.nextLine();
        Produccion p = buscarProduccion(codigo);
        if (p != null) {
            System.out.println("Producción encontrada: " + p);
        } else {
            System.out.println("No existe producción con ese código.");
        }
    }

    public static void eliminarProduccion() {
        System.out.print("Código a eliminar: ");
        String codigo = teclado.nextLine();
        for (int i = 0; i < contador; i++) {
            if (producciones[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < contador - 1; j++) {
                    producciones[j] = producciones[j + 1];
                }
                producciones[--contador] = null;
                System.out.println("Producción eliminada correctamente.");
                return;
            }
        }
        System.out.println("No se encontró una producción con ese código.");
    }

    public static void modificarProduccion() {
        System.out.print("Código de la producción: ");
        String codigo = teclado.nextLine();
        Produccion p = buscarProduccion(codigo);

        if (p == null) {
            System.out.println("No se encontró una producción con ese código.");
            return;
        }

        System.out.print("Nuevo título: ");
        String nuevoTitulo = teclado.nextLine();
        p.setTitulo(nuevoTitulo);

        if (p instanceof Pelicula peli) {
            System.out.print("Nuevo género: ");
            String nuevoGenero = teclado.nextLine();
            peli.setGenero(nuevoGenero);
            System.out.println("Película modificada correctamente.");
        } else if (p instanceof Serie serie) {
            System.out.print("Nuevo número de temporadas: ");
            int nuevasTemporadas = teclado.nextInt();
            teclado.nextLine();
            serie.setTemporadas(nuevasTemporadas);
            System.out.println("Serie modificada correctamente.");
        } else {
            System.out.println("Tipo de producción desconocido.");
        }
    }


    public static void crearPelicula() {
        System.out.print("Código: ");
        String codigo = teclado.nextLine();
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Fecha de estreno (YYYY-MM-DD): ");
        String fecha = teclado.nextLine();
        System.out.print("Duración (min): ");
        int duracion = teclado.nextInt();
        teclado.nextLine();
        System.out.print("Género: ");
        String genero = teclado.nextLine();

        Director[] directores = { directorPelicula };
        Pelicula peli = new Pelicula(codigo, titulo, fecha, duracion, directores, genero);
        agregarProduccion(peli);
    }

    public static void crearSerie() {
        System.out.print("Código: ");
        String codigo = teclado.nextLine();
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Fecha de estreno (YYYY-MM-DD): ");
        String fecha = teclado.nextLine();
        System.out.print("Duración promedio (min): ");
        int duracion = teclado.nextInt();
        System.out.print("Número de temporadas: ");
        int temporadas = teclado.nextInt();
        teclado.nextLine();

        Director[] directores = { directorSerie };
        Serie serie = new Serie(codigo, titulo, fecha, duracion, directores, temporadas);
        agregarProduccion(serie);
    }

    public static void guardarArchivo() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("producciones.dat"))) {
            out.writeObject(producciones);
            out.writeInt(contador);
            System.out.println("Archivo guardado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static void leerArchivo() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("producciones.dat"))) {
            producciones = (Produccion[]) in.readObject();
            contador = in.readInt();
            System.out.println("Producciones cargadas correctamente. Total: " + contador);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}