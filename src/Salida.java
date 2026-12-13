import java.io.FileWriter;
import java.io.IOException;

public class Salida {

	//Guarda el valor del argumento -g
	private boolean salidaGrafica;
	//Guarda el valor del argumento [salida]
	private String salidaFichero;
	
	private int[] solucion;
	private RegistroIF caballo;
	
	public Salida (boolean salidaGrafica, String salidaFichero, int[] solucion, RegistroIF caballo) {
		this.salidaGrafica = salidaGrafica;
		this.salidaFichero = salidaFichero;
		this.solucion = solucion;
		this.caballo = caballo;
	}
	
	//Método para presentar la solución como lista ordenada. Primero el caballo y luego las reinas, siguiendo el orden de las columnas
	private String textoLista() {
		String solucionTexto = caballo.aTexto();
		for(int i=0; i<Tablero.N; i++) {
			if(solucion[i] != Tablero.CABALLO) {
				RegistroIF r = new Registro(solucion[i], i);
				solucionTexto += " " + r.aTexto();
			}
		}
		solucionTexto += "\n";
		
		return solucionTexto;
	
	}
	
	//Método para presentar la solución como tablero.
	private String textoTablero() {
		StringBuilder sb = new StringBuilder();
		sb.append("\n");
		sb.append("  ---------------------------------");
		sb.append("\n");
		for(int fila=Tablero.N; fila>0; fila--) {
			sb.append(fila+ " |");
			for(int col=0; col<Tablero.N; col++) {
				//Comprobamos si es columna de caballo
				if(solucion[col] == Tablero.CABALLO) {
					//Si es columna de caballo preguntamos por la fila
					if(caballo.getFila() == fila) {
						sb.append(" C |");
					//Si no es fila de caballo, pero sí columna, sabemos que tiene que ir vacía
					}else {
						sb.append("   |");
					}
				//Si no es columna de caballo, comprobamos si tiene reina
				}else {
					if(solucion[col] == fila) {
						sb.append(" R |");
					}else {
						sb.append("   |");
					}
				}
			}
			sb.append("\n");
			sb.append("  ---------------------------------");
			sb.append("\n");
			
		}
		sb.append("    a   b   c   d   e   f   g   h ");
		sb.append("\n");
		return sb.toString();
	}
	
	//Método para enviar la solución ya ordenada a consola o a fichero
	private void enviar(String texto) {
		// Si llega sin argumento para escribir en fichero, lo mandamos directamente a consola
		if(salidaFichero == null) {
			System.out.println(texto);
		//Escribimos la solución en el fichero que llega como argumento (salidaFichero)
		}else {
			try (FileWriter fichero = new FileWriter(salidaFichero)) {				
				fichero.append(texto);
			} catch (IOException io){
				System.err.println("Error: " + io.getMessage());
			}
		}
	}
	
	//Método que primero decide si hay, o no, salida gráfica. Y después lo manda a fichero o a consola.
	public void escribir() {
		if(salidaGrafica) {
			enviar(textoTablero());
		}else {
			enviar(textoLista());
		}
		
	}

}
