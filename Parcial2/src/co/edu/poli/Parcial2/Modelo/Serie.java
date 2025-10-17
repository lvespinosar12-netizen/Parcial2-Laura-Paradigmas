package co.edu.poli.Parcial2.Modelo;

public class Serie extends Produccion {
	
    private int temporadas;

    public Serie(String codigo, String titulo, String fechaEstreno, int duracion, Director[] directores, int temporadas) {
        super(codigo, titulo, fechaEstreno, duracion);
        this.temporadas = temporadas;
    }

    public int getTemporadas() { return temporadas; }
    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }
    
    

    @Override
    public String toString() {
        return super.toString() + ", Temporadas: " + temporadas;
    }
}
