package gato.interface1;

public class Tablero3x3 implements Tablero {

	private char[][] celdas = new char[3][3];

	public void mostrar() {
		System.out.println("Tablero:");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(celdas[i][j] == '\0' ? "-" : celdas[i][j]);
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public boolean colocarFicha(int fila, int columna, char simbolo) {
		if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3 && celdas[fila][columna] == '\0') {
			celdas[fila][columna] = simbolo;
			return true;
		}
		return false;
	}

	public boolean hayGanador(char simbolo) {
//		 filas y columnas 
		for (int i = 0; i < 3; i++) {
			if (celdas[i][0] == simbolo && celdas[i][1] == simbolo && celdas[i][2] == simbolo)
				return true;
			if (celdas[0][i] == simbolo && celdas[1][i] == simbolo && celdas[2][i] == simbolo)
				return true;
		}
		// diagonales
		if (celdas[0][0] == simbolo && celdas[1][1] == simbolo && celdas[2][2] == simbolo) {
		return true;
		}
		if (celdas[0][2] == simbolo && celdas[1][1] == simbolo && celdas[2][0] == simbolo) {
			return true;
		}
		return false;
	}

	
	
	public boolean estaLleno() {
		for (char[] fila : celdas) {
			for (char celda : fila) {
				if (celda == '\0')
					return false;
			}
		}
		return true;
	}

}
