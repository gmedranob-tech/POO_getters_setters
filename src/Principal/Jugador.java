package Principal;

public class Jugador {
	
	    private int puntajeActual;
	    private int puntajeMaximo;

	    public void actualizarPuntaje(int nuevoPuntaje) {
	        if (nuevoPuntaje >= 0) {
	            puntajeActual = nuevoPuntaje;
	            if (nuevoPuntaje > puntajeMaximo)
	                puntajeMaximo = nuevoPuntaje;
	        }
	    }
	}

