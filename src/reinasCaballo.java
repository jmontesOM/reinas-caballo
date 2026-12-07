
public class reinasCaballo {

	
	public static void main(String[] args) {
		
		//POsicion caballo
		RegistroIF caballo = Registro.desdeTexto("5a");
		
		//Instancia VueltaAtras
		VueltaAtras reinasC = new VueltaAtras(caballo);
		int[] s = new int[8];
		if(reinasC.resolverProblema()) {
			 s = reinasC.getSolucion();
			for (int i=0; i<s.length; i++) {
				System.out.print(s[i] + " ");
			}
		}else {
			System.out.println("No hay solucion");
		}
		
		Salida salida = new Salida(true, "test", reinasC.getSolucion(), caballo);
		salida.escribir();
		
		/* 
		for (int i=0; i<solucion.length; i++) {
			System.out.print(solucion[i] + " ");
		}
		
		System.out.println("");
		
		for (int i=0; i<solucion.length; i++) {
			RegistroIF rSol = new Registro(solucion[i], i);
			System.out.print(rSol.aTexto() + " ");
		}
		
		System.out.println("\n" + "Posición caballo: " + caballo.aTexto());
		
		IMPRIMIR ARGUMENTOS
		System.out.println("Cantidad argumentos: " + args.length);
		
		for(int i=0; i<args.length; i++) {
			System.out.println("Arg " + (i+1) + ": " + args[i]);
		}
		
	*/
	
	}
	
}
