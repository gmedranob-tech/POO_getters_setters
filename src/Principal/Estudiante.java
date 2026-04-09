package Principal;

public class Estudiante {
	
	    private double promedio;

	    public void setPromedio(double promedio) {
	        if (promedio >= 0 && promedio <= 100)
	            this.promedio = promedio;
	    }

	    public boolean esBecado() {
	        return promedio >= 85;
	    }
	}

