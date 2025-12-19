package gato.interface1;

public interface Jugador {
	abstract char getSimbolo(); // X o O
	abstract int[] movimiento(Tablero tablero); // devuelve las coordenasdas [fila ,columna]

}
