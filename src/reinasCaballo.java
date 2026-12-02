import java.util.Stack;

public class reinasCaballo {

	static final int N = 8;
	static final int VACIA = 0;
	static final int CABALLO = -1;
	
	public static void main(String[] args) {
		
		//POsicion caballo
		RegistroIF caballo = Registro.desdeTexto("1e");
		final int colCaballo = caballo.getColumna();
		
		// Array para guardar las soluciones
		int[] solucion = new int[N];
		solucion[colCaballo] = CABALLO;
		
		//Pila
		Stack<RegistroIF> pila = new Stack<>();
		
		//Inicializar pila con todas las filas de la primera columna o segunda cuando el caballo esté en la primera columna
		int primeraColumna = colCaballo == 0 ? 1 : 0;
		for(int i=1; i<=N; i++) {
			pila.push(new Registro(i, primeraColumna));			
		}
		
		//Recorrer elementos mientras la pila no vacia o no se haya encontrado solucion
		boolean solucionEncontrada = false;
		//ultima columna en la que vamos a tener reinas
		int ultimaColumna = colCaballo != N-1 ? N-1 : N-2;
		while(!pila.isEmpty() && !solucionEncontrada) {
			RegistroIF r = pila.pop();
			int k = r.getColumna();
			if(completable(r, solucion, caballo)) {
				solucion[k] = r.getFila();
				//La condicion de solución completa será K=N-1 cuando el caballo no esté en la última columna, en cuyo caso sera k=N-2
				if(k == ultimaColumna) {
					solucionEncontrada = true;
				}else {
					//Antes de apilar la siguiente columna, comprobamos que en ella no esté el caballo
					int siguiente = k+1 == colCaballo ? k+2 : k+1;
					for(int i=1; i<=N; i++) {
						pila.push(new Registro(i, siguiente));
					}
				}
			}
		}
		
		for (int i=0; i<solucion.length; i++) {
			System.out.print(solucion[i] + " ");
		}
		
		System.out.println("");
		
		for (int i=0; i<solucion.length; i++) {
			RegistroIF rSol = new Registro(solucion[i], i);
			System.out.print(rSol.aTexto() + " ");
		}
		
		System.out.println("\n" + "Posición caballo: " + caballo.aTexto());
		
		/* IMPRIMIR ARGUMENTOS
		System.out.println("Cantidad argumentos: " + args.length);
		
		for(int i=0; i<args.length; i++) {
			System.out.println("Arg " + (i+1) + ": " + args[i]);
		}
		
	*/
	
	}
	
	static boolean completable(RegistroIF r, int[] s, RegistroIF c) {
		int k = r.getColumna();
		int f = r.getFila();
		
		//Comprobar fila y diagonal de la reina candidata con el caballo
		if(f == c.getFila() || Math.abs(f-c.getFila()) == Math.abs(c.getColumna()-k)) {
			return false;
		}
		
		// Comprobamos si el producto de el valor absoluto de la diferencia entre filas por el valor absoluto de la diferencia entre conlumnas es 2
		if(Math.abs(c.getFila()-f) * Math.abs(c.getColumna()-k) == 2) {
			return false;
		}
		
		for(int i=0; i<k; i++) {
			//Nos saltamos la columna si es la columna de caballo
			if(s[i] != CABALLO) {
				if(s[i] == f || Math.abs(s[i]-f)== Math.abs(i-k)) {
					return false;
				}
			}
		}
		return true;
	}

}
