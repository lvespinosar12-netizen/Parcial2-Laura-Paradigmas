package co.edu.poli.Parcial2.Servicios;


import co.edu.poli.Parcial2.Modelo.Produccion;

import java.io.Serializable;

public class ImplementacionOperacionCRUD implements OperacionCRUD, Serializable {

    private static final int MAX_PRODUCCIONES = 10;
    private Produccion[] producciones = new Produccion[MAX_PRODUCCIONES];
    private int contador = 0;

    @Override
    public void crear(Produccion obj) {
        if (contador < MAX_PRODUCCIONES) {
            producciones[contador++] = obj;
        } else {
            System.out.println("No se pueden agregar más producciones (arreglo lleno).");
        }
    }

    @Override
    public Produccion leer(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (producciones[i].getCodigo().equalsIgnoreCase(codigo)) {
                return producciones[i];
            }
        }
        return null;
    }

    @Override
    public void actualizar(Produccion obj) {
        for (int i = 0; i < contador; i++) {
            if (producciones[i].getCodigo().equalsIgnoreCase(obj.getCodigo())) {
                producciones[i] = obj;
                return;
            }
        }
        System.out.println("Producción no encontrada para actualizar.");
    }

    @Override
    public void eliminar(String codigo) {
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
        System.out.println("No se encontró la producción con ese código.");
    }

    @Override
    public void listaTodo() {
        if (contador == 0) {
            System.out.println("No hay producciones registradas.");
            return;
        }
        System.out.println("\n--- LISTA DE PRODUCCIONES ---");
        for (int i = 0; i < contador; i++) {
            System.out.println(producciones[i]);
        }
    }
}