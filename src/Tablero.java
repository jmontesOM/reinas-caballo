
public class Tablero {
	
	static final int N = 8;
	static final int VACIA = 0;
	static final int CABALLO = -1;
	
	private int[] solucion;
	private RegistroIF caballo;
	
	
	public Tablero(RegistroIF caballo) {
		solucion = new int[N];
		this.caballo = caballo;
		solucion[caballo.getColumna()] = CABALLO;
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
		
		// Comprobamos si el producto de el valor absoluto de la diferencia entre filas por el valor absoluto de la diferencia entre columnas es 2
		if(Math.abs(filaCaballo-filaReina) * Math.abs(colCaballo-colReina) == 2) {
			return false;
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
