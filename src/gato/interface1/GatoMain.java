package gato.interface1;

public class GatoMain {

	public static void main(String[] args) {
		Tablero tablero = new Tablero3x3();
		Jugador j1 = new JugadorHumano('X');
		Jugador j2 = new JugadorCompu('O');
		Juego juego = new JuegoGato(tablero, j1, j2);
		juego.iniciar();
	}

}
