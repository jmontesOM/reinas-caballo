import java.util.Stack;

public class VueltaAtras {
	
	private final Tablero tablero;
	private final boolean traza;
	
	public VueltaAtras(RegistroIF caballo, boolean traza) {
		this.tablero = new Tablero(caballo);
		this.traza = traza;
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
		trazar("Empezamos apilando todos los elementos de la columna " + (char)('a'+primeraColumna) + "\n");
		
		//Voy a usar esta variable para saber cuando aparece una vuelta atrás
		int ultimaColumnaApilada = primeraColumna;
		
		//Recorrer elementos mientras la pila no vacia o no se haya encontrado solucion
		boolean solucionEncontrada = false;
		//ultima columna en la que vamos a tener reinas
		int ultimaColumna = colCaballo != Tablero.N-1 ? Tablero.N-1 : Tablero.N-2;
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
				//La condicion de solución completa será N-1 cuando el caballo no esté en la última columna, en cuyo caso sera k=N-2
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
	
	private void trazar(String mensaje) {
		if(traza) {
			System.out.println(mensaje);
		}
	}
}
