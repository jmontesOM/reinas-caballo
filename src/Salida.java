import java.io.FileWriter;
import java.io.IOException;

public class Salida {

	private boolean salidaGrafica;
	private String salidaFichero;
	
	private int[] solucion;
	private RegistroIF caballo;
	
	public Salida (boolean salidaGrafica, String salidaFichero, int[] solucion, RegistroIF caballo) {
		this.salidaGrafica = salidaGrafica;
		this.salidaFichero = salidaFichero;
		this.solucion = solucion;
		this.caballo = caballo;
	}
	
	//Método para presentar la solución como texto ordenada. Primero el caballo y luego las reinas, siguiendo el orden de las columnas
	private String textoLista() {
		String solucionTexto = caballo.aTexto();
		for(int i=0; i<Tablero.N; i++) {
			if(solucion[i] != Tablero.CABALLO) {
				RegistroIF r = new Registro(solucion[i], i);
				solucionTexto += " " + r.aTexto();
			}
		}
		
		return solucionTexto;
	
	}
	
	//Metodo para enviar la solución ya ordenada a consola o a fichero
	private void enviar(String texto) {
		// Si llega sin argumento para escribir en fichero, lo mandamos directamente a consola
		if(salidaFichero == null) {
			System.out.println(texto);
		//Escribimos la solución en el fichero que llega como argumento (salidaFichero)
		}else {
			try (FileWriter fichero = new FileWriter(salidaFichero)) {				
				fichero.append(texto);
			} catch (IOException io){
				System.err.println("Error " + io.getMessage());
			}
		}
	}
	
	//Método para presentar la solucion como tablero.
	private String textoTablero() {
		String solucionTexto;
		
		for(int col=0; col<Tablero.N; col++) {
			
		}
	}
}
