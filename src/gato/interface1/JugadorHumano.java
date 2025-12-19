package gato.interface1;

import java.util.Scanner;

public class JugadorHumano implements Jugador {
	private char simbolo;
	private Scanner scanner = new Scanner(System.in);

	public JugadorHumano(char simbolo) {
		this.simbolo = simbolo;
	}

	@Override
	public char getSimbolo() {
		return simbolo;
	}

	

	@Override
	public int[] movimiento(Tablero tablero) {
		System.out.println("Jugador " + simbolo + ", ingresa fila presiona enter y columna presiona enter(?-?): ");
		try {
			int fila = scanner.nextInt();
			int columna = scanner.nextInt();
			return new int[]{fila, columna};
			} catch (Exception e) {
				System.out.println("Entrada inválida, intenta de nuevo."); 
				return new int[]{0,0}; // nunca null }
		}
	}

}
