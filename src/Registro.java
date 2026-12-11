
public class Registro implements RegistroIF {

	private int columna;
	private int fila;
	
	public Registro (int fila, int columna) {
		this.fila = fila;
		this.columna = columna;
	}
	
	//Para leer la posición del caballo desde texto 
	public static Registro desdeTexto(String pos) {
		int fila = pos.charAt(0) - '0';
		int columna = pos.charAt(1) - 'a';
		return new Registro(fila, columna);
	}
	
	//Comprobar si el texto recibido es una posición válida para el caballo
	public static boolean esPosicionValida(String pos) {
		//La longitud de la cadena tiene que ser 2
		if(pos.length() != 2) {
			return false;
		}
		
		//El primer caracter tiene que estar entre 1 y 8
		if(pos.charAt(0) < '1' || pos.charAt(0) > '8') {
			return false;
		}
		
		//El segundo caracter tiene que star entre a y h
		if(pos.charAt(1) < 'a' || pos.charAt(1) > 'h') {
			return false;
		}
		
		//Tiene que estar en el borde. Esto es, cualquier columna de las filas 1 y 8, o columnas a/h
		if(pos.charAt(0) != '1' && pos.charAt(0) != '8' && (pos.charAt(1) != 'a' && pos.charAt(1) != 'h')) {
			return false;
		}
		
		return true;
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
