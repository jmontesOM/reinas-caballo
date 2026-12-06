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
	
	private void enviar(String texto) {
		if(salidaFichero == null) {
			System.out.println(texto);
		}else {
			try (FileWriter fichero = new FileWriter(salidaFichero)) {				
				fichero.append(texto);
			} catch (IOException io){
				System.err.println("Error " + io.getMessage());
			}
		}
	}
}
