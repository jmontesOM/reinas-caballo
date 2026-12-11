import java.util.ArrayList;

public class Tablero {
	//Número de columnas del tablero
	static final int N = 8;
	//Identificador del caballo en el array solución
	static final int CABALLO = -1; 
	//Array que almacena el estado del tablero
	private int[] solucion;
	//Posición del caballo en el tablero
	private RegistroIF caballo;
	//Casillas a las que puede saltar el caballo
	private ArrayList<RegistroIF> casillasAtacadas= new ArrayList<>();
	
	public Tablero(RegistroIF caballo) {
		solucion = new int[N];
		this.caballo = caballo;
		solucion[caballo.getColumna()] = CABALLO;
		
		//Calcular los posibles saltos del caballo
		int[] filas = {1,1,2,2,-1,-1,-2,-2};
		int[] columnas = {-2,2,-1,1,-2,2,-1,1};
		
		for(int i=0; i<8; i++) {
			int f = caballo.getFila() + filas[i];
			int c = caballo.getColumna() + columnas[i];
			if(posicionValida(f, c)) {
				casillasAtacadas.add(new Registro(f, c));
			}
		}
	}
	
	//Método para comprobar que el caballo salta a una posición válida (dentro del tablro)
	private boolean posicionValida(int f, int c) {
		if((f>0 && f<N+1) && (c>=0 && c<N)) {
			return true;
		}
		return false;
	}
	
	//Devuelve la posición del caballo
	public RegistroIF getCaballo() {
		return caballo;
	}
	
	//Devuelve una copia del estado del tablero
	public int[] getSolucion() {
		return solucion.clone();
	}
	
	//Añade una reina a la solución parcial
	public void colocarReina(RegistroIF r) {
		solucion[r.getColumna()] = r.getFila();
	}
	
	//Método para comprobar si la reina candidata representa una solución parcial completable
	public boolean completable(RegistroIF r) {
		int colReina = r.getColumna();
		int filaReina = r.getFila();
		
		int colCaballo = caballo.getColumna();
		int filaCaballo = caballo.getFila();
		
		//Comprobar fila y diagonal de la reina candidata con el caballo
		if(filaReina == filaCaballo || Math.abs(filaReina-filaCaballo) == Math.abs(colCaballo-colReina)) {
			return false;
		}
		
		// Comprobamos si la reina se encuentra en alguna de las casillas que amenaza el caballo
		for(RegistroIF casilla: casillasAtacadas) {
			if(casilla.getColumna() == colReina && casilla.getFila() == filaReina) {
				return false;
			}
		}
		
		for(int i=0; i<colReina; i++) {
			//Nos saltamos la columna si es la columna del caballo
			if(solucion[i] != CABALLO) {
				if(solucion[i] == filaReina || Math.abs(solucion[i]-filaReina)== Math.abs(i-colReina)) {
					return false;
				}
			}
		}
		return true;
	}
	
}
