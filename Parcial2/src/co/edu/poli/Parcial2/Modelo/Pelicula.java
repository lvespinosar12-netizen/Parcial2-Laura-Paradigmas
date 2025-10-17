package co.edu.poli.Parcial2.Modelo;

public class Pelicula extends Produccion {
	
    private String genero;

    public Pelicula(String codigo, String titulo, String fechaEstreno, int duracion, Director[] directores, String genero) {
        super(codigo, titulo, fechaEstreno, duracion);
        this.genero = genero;
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    @Override
    public String toString() {
        return super.toString() + ", Género: " + genero;
    }
}
