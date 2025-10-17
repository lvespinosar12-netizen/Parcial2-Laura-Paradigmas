package co.edu.poli.Parcial2.Servicios;

import co.edu.poli.Parcial2.Modelo.Produccion;
	
	public interface OperacionCRUD {

	    void crear(Produccion obj);
	    Produccion leer(String codigo);
	    void actualizar(Produccion obj);
	    void eliminar(String codigo);
	    void listaTodo();	

	}
