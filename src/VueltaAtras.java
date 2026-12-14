import java.util.Stack;

public class VueltaAtras {
	
	//Instancia de Tablero
	private final Tablero tablero;
	//Indica si se muestran las trazas (-t)
	private final boolean traza;
	
	public VueltaAtras(RegistroIF caballo, boolean traza) {
		this.tablero = new Tablero(caballo);
		this.traza = traza;
	}
	
	//Inicia la pila con los elementos de la primera columna y ejecuta el bucle que la va reccorriendo hasta que se vacía o se llega a una solución
	public boolean resolverProblema() {
	
		int colCaballo = tablero.getCaballo().getColumna();
		
		//Pila con las opciones pendientes de explorar
		Stack<RegistroIF> pila = new Stack<>();
		
		//Inicializar pila con todas las filas de la primera columna o segunda cuándo el caballo esté en la primera columna
		int primeraColumna = colCaballo == 0 ? 1 : 0;
		for(int fila=1; fila<=Tablero.N; fila++) {
			pila.push(new Registro(fila, primeraColumna));
		}
		trazar("Empezamos apilando todos los elementos de la columna " + (char)('a'+primeraColumna) + "\n");
		
		//Se usa para detectar cuando hay una vuelta atrás
		int ultimaColumnaApilada = primeraColumna;
		
		boolean solucionEncontrada = false;
		//ultima columna en la que vamos a tener reinas
		int ultimaColumna = colCaballo != Tablero.N-1 ? Tablero.N-1 : Tablero.N-2;
		//Recorrer elementos mientras la pila no vacía y no se haya encontrado solución
		while(!pila.isEmpty() && !solucionEncontrada) {
			RegistroIF r = pila.pop();
			if(ultimaColumnaApilada > r.getColumna()) {
				trazar("Ocurre vuelta atrás, volvemos de la columna " + (char)('a'+ultimaColumnaApilada) + " a la " + (char)('a' + r.getColumna()));
				ultimaColumnaApilada = r.getColumna();
			}
			trazar("Sacamos el elemento " + r.aTexto() + " de la pila");
			
			int k = r.getColumna();
			if(tablero.completable(r)) {
				trazar("Es completable, añadimos " + r.aTexto() + " a la solución");
				tablero.colocarReina(r);
				//La condicion de solución completa será N-1 cuando el caballo no esté en la última columna, en cuyo caso será k=N-2
				if(k == ultimaColumna) {
					trazar("Solución encontrada. Se muestra a continuación:");
					solucionEncontrada = true;
				}else {
					//Antes de apilar la siguiente columna, comprobamos que en ella no esté el caballo
					int siguiente = k+1 == colCaballo ? k+2 : k+1;
					for(int fila=1; fila<=Tablero.N; fila++) {
						pila.push(new Registro(fila, siguiente));
					}
					ultimaColumnaApilada = siguiente;
					if(siguiente == k+2) {
						trazar("En la siguiente columna, la " + (char)('a'+k+1) + ", está el caballo. La saltamos y apilamos la columna " + (char)('a' + siguiente) + "\n" );
					}else {
						trazar("Apilamos la siguiente columna, la " + (char)('a'+siguiente) + "\n");
					}
				}
			}else {
				trazar("No es completable, lo descartamos \n");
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
	
	//Permite imprimir las trazas de vuelta atrás
	private void trazar(String mensaje) {
		if(traza) {
			System.out.println(mensaje);
		}
	}
}
