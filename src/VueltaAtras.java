import java.util.Stack;

public class VueltaAtras {
	
	private final Tablero tablero;
	
	public VueltaAtras(RegistroIF caballo) {
		this.tablero = new Tablero(caballo);
	}
	
	public boolean resolverProblema() {
	
		int colCaballo = tablero.getCaballo().getColumna();
		
		//Pila con las opciones pendientes de explorar
		Stack<RegistroIF> pila = new Stack<>();
		
		//Inicializar pila con todas las filas de la primera columna o segunda cuando el caballo esté en la primera columna
		int primeraColumna = colCaballo == 0 ? 1 : 0;
		for(int fila=1; fila<=Tablero.N; fila++) {
			pila.push(new Registro(fila, primeraColumna));			
		}
		
		//Recorrer elementos mientras la pila no vacia o no se haya encontrado solucion
		boolean solucionEncontrada = false;
		//ultima columna en la que vamos a tener reinas
		int ultimaColumna = colCaballo != Tablero.N-1 ? Tablero.N-1 : Tablero.N-2;
		while(!pila.isEmpty() && !solucionEncontrada) {
			RegistroIF r = pila.pop();
			int k = r.getColumna();
			if(tablero.completable(r)) {
				tablero.colocarReina(r);
				//La condicion de solución completa será N-1 cuando el caballo no esté en la última columna, en cuyo caso sera k=N-2
				if(k == ultimaColumna) {
					solucionEncontrada = true;
				}else {
					//Antes de apilar la siguiente columna, comprobamos que en ella no esté el caballo
					int siguiente = k+1 == colCaballo ? k+2 : k+1;
					for(int fila=1; fila<=Tablero.N; fila++) {
						pila.push(new Registro(fila, siguiente));
					}
				}
			}
		}
		
		return solucionEncontrada;
	
	}
	
	public int[] getSolucion() {
		return tablero.getSolucion();
	}
	
	public RegistroIF getCaballo() {
		return tablero.getCaballo();
	}
	
}
