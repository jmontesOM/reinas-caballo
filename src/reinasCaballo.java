import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
	
public class reinasCaballo {
	
	public static void main(String[] args) {
		
		boolean traza = false;
		boolean ayuda = false;
		boolean grafica = false;
		String ficheroEntrada = null;
		String ficheroSalida = null;
		
		//Empezamos recorriendo los argumentos
		//Si el argumento no empieza por "-" se trata de un fichero, el primero es el de entrada y el segndo el de salida
		int c = 1;
		for(int i=0; i<args.length; i++) {
			if(args[i].startsWith("-")) {
				switch (args[i]) {
					case "-t":
						traza = true;
						break;
					case "-h":
						ayuda = true;
						break;
					case "-g":
						grafica = true;
						break;
					default:
						System.err.println("Error: Argumento desconocido, use -h si necesita conocer la sintaxis del comando");
						return;
				}
			}else {
				if(c == 1) {
					ficheroEntrada = args[i];
					c++;
				}else if(c == 2){
					ficheroSalida = args[i];
					c++;
				}else {
					System.err.println("Error: Se han recibido más de dos ficheros, use -h si necesita conocer la sintaxis del comando");
					return;
				}
			}
		}
		
		//Si se lee el argumento de ayuda, se muestra la ayuda y no se ejecuta el programa:
		if(ayuda) {
			System.out.println("SINTAXIS DEL COMANDO:");
			System.out.println("reinasCaballo [-t][-h] [-g] [fichero entrada] [fichero salida]");
			
			System.out.println("\t" + "-t" + "\t" + "Traza cada paso");
			System.out.println("\t" + "-h" + "\t" + "Muestra esta ayuda");
			System.out.println("\t" + "-g" + "\t" + "Modo salida gráfica");
			System.out.println("\t" + "[fichero entrada]" + "\t" + "Posición del caballo (filacolumna)");
			System.out.println("\t" + "[fichero salida]" + "\t" + "Posiciones del caballo y de las reinas, o tablero gráfico");
			
			return;
		}
		
		//Leer entrada y comprobar si es válida. Si lo es, inicializar caballo. En caso contrario, cerrar programa.
		String posicion = null;
		if(ficheroEntrada == null) {
			System.err.println("Error: Se debe indicar un fichero de entrada con la posición del caballo");
			return;
		}else {
			try(BufferedReader br = new BufferedReader(new FileReader(ficheroEntrada))){
				posicion = br.readLine();
				while(posicion != null && posicion.trim().isEmpty()) {
					posicion = br.readLine();
				}
			} catch (IOException io){
				System.err.println("Error: " + io.getMessage());
				return;
			}
		}
		//Si posicion termina en null, es que el fichero está vacío o solo tenía líneas en blanco
		if(posicion == null) {
			System.err.println("Error: El contenido del fichero no es válido");
			return;
		}
		
		//Hacer comprobaciones (que solo tenga dos caracteres, de los cuales el primero es número y el segundo letra). También hay que comprobar que el caballo esté en el borde del tablero
		if(!Registro.esPosicionValida(posicion.trim())) {
			System.err.println("Error: El contenido del fichero de entrada no es válido");
			return;
		}
		
		//Ya podemos declarar la posicion del caballo
		RegistroIF caballo = Registro.desdeTexto(posicion.trim());
				
		//Comprobar si ya existe fichero de salida. Si existe, cerrar programa
		if(ficheroSalida != null && new File(ficheroSalida).exists()) {
			System.err.println("Error: El fichero de salida seleccionado ya existe");
			return;
		}
		
		
		//Si hasta aquí todo está bien, se puede empezar con la vuelta atrás
		VueltaAtras reinasC = new VueltaAtras(caballo, traza);
		if(reinasC.resolverProblema()) {
			int[] solucion = reinasC.getSolucion();
			Salida salida = new Salida(grafica, ficheroSalida, solucion, caballo);
			salida.escribir();
		}else {
			System.err.println("Error: El problema no tiene solución");
			return;
		}
	
	}
	
}
