package gato.interface1;

public class JugadorCompu implements Jugador {
	private char simbolo;

	public JugadorCompu(char simbolo) {
		this.simbolo = simbolo;
	}

	@Override
	public char getSimbolo() {
		return simbolo;
	}


	@Override
	public int[] movimiento(Tablero tablero) {
		int fila = (int)(Math.random() * 3);
		int columna = (int)(Math.random() * 3);
		System.out.println("Computadora juega en: " + fila + ", " + columna);
		return new int[]{fila, columna}; // nunca null
	}

}
