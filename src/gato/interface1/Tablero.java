package gato.interface1;

public interface Tablero {
	void mostrar(); 
	boolean colocarFicha(int fila, int columna, char simbolo); 
	boolean hayGanador(char c);
	boolean estaLleno();

}
