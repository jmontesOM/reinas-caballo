
public class Registro implements RegistroIF {

	private int columna;
	private int fila;
	
	public Registro (int fila, int columna) {
		this.fila = fila;
		this.columna = columna;
	}
	
	//Para leer la posicion del caballo desde texto 
	public static Registro desdeTexto(String pos) {
		int fila = pos.charAt(0) - '0';
		int columna = pos.charAt(1) - 'a';
		return new Registro(fila, columna);
	}
	
	@Override
	public String aTexto() {
		return "" + fila + (char) ('a' + columna);
	}
	
	@Override
	public int getColumna(){
		return columna;
	}
	
	@Override
	public int getFila(){
		return fila;
	}
	
}
