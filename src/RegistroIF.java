//Representa una casilla del tablero (fila y columna)
public interface RegistroIF {
	int getFila(); //Devuelve la fila (de la 1 a la 8)
	int getColumna(); //Devuelve la columna (de la 0 a la 7)
	String aTexto(); //Devuelve la posición en formato filacolumna
}
