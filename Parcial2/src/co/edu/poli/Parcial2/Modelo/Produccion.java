package co.edu.poli.Parcial2.Modelo;

	import java.io.Serializable;

	public abstract class Produccion implements Serializable {
	    private String codigo;
	    private String titulo;
	    private String fechaEstreno;
	    private int duracion;

	    public Produccion(String codigo, String titulo, String fechaEstreno, int duracion) {
	        this.codigo = codigo;
	        this.titulo = titulo;
	        this.fechaEstreno = fechaEstreno;
	        this.duracion = duracion;
	    }

	    public void setCodigo(String codigo) {
			this.codigo = codigo;
		}


		public void setFechaEstreno(String fechaEstreno) {
			this.fechaEstreno = fechaEstreno;
		}


		public void setDuracion(int duracion) {
			this.duracion = duracion;
		}


		public String getCodigo() { return codigo; }
	    public String getTitulo() { return titulo; }
	    public String getFechaEstreno() { return fechaEstreno; }
	    public int getDuracion() { return duracion; }

	    public void setTitulo(String titulo) { this.titulo = titulo; }

	    @Override
	    public String toString() {
	        return "Código: " + codigo + ", Título: " + titulo + ", Fecha: " + fechaEstreno + ", Duración: " + duracion + " min";
	    }
	}
