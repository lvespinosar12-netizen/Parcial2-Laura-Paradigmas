package co.edu.poli.Parcial2.Modelo;

import java.io.Serializable;

public class Director implements Serializable {
    private int id;
    private String nombre;
    private String pais;

    public Director(int id, String nombre, String pais) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
    }

    public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getPais() {
		return pais;
	}


	public void setPais(String pais) {
		this.pais = pais;
	}


	@Override
    public String toString() {
        return nombre + " (" + pais + ")";
    }
}