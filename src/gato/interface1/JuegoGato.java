package gato.interface1;

class JuegoGato implements Juego { 
	private Tablero tablero;
	private Jugador jugador1;
	private Jugador jugador2;
	
	public JuegoGato(Tablero tablero, Jugador j1, Jugador j2) { 
		this.tablero = tablero;
		this.jugador1 = j1;
		this.jugador2 = j2; 
	} 
	
	
	public void iniciar() {
		Jugador actual = jugador1;
		while (true) {
			tablero.mostrar();
		int[] mov = actual.movimiento(tablero);
		if (!tablero.colocarFicha(mov[0], mov[1], actual.getSimbolo())) {
			System.out.println("Movimiento inválido, intenta de nuevo.");
			continue; 
			}
		if (tablero.hayGanador(actual.getSimbolo())) { 
			tablero.mostrar();
			System.out.println("¡Jugador " + actual.getSimbolo() + " gana!"); break;
			}
		
		if (tablero.estaLleno()) {
			tablero.mostrar();
			System.out.println("¡Empate!"); break;
			}
		actual = (actual == jugador1) ? jugador2 : jugador1;
		}
	} 
}