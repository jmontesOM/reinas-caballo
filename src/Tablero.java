import java.util.ArrayList;

public class Tablero {
	
	static final int N = 8;
	static final int VACIA = 0;
	static final int CABALLO = -1;
	
	private int[] solucion;
	private RegistroIF caballo;
	
	ArrayList<RegistroIF> casillasAtacadas= new ArrayList<>();
	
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
	
	//Método para comprobar que el caballo salta a una posición válida (dentro del tablero)
	private boolean posicionValida(int f, int c) {
		if((f>0 && f<9) && (c>=0 && c<8)) {
			return true;
		}
		return false;
	}
	
	public RegistroIF getCaballo() {
		return caballo;
	}
	
	public int[] getSolucion() {
		return solucion.clone();
	}
	
	public void colocarReina(RegistroIF r) {
		solucion[r.getColumna()] = r.getFila();
	}
	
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
			if(casilla.getColumna() == r.getColumna() && casilla.getFila() == r.getFila()) {
				return false;
			}
		}
		
		for(int i=0; i<colReina; i++) {
			//Nos saltamos la columna si es la columna de caballo
			if(solucion[i] != CABALLO) {
				if(solucion[i] == filaReina || Math.abs(solucion[i]-filaReina)== Math.abs(i-colReina)) {
					return false;
				}
			}
		}
		return true;
	}
	
}
