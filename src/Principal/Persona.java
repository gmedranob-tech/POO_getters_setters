package Principal;

public class Persona {
	
	    private String nombre;
	    private int edad;

	    public void setNombre(String nombre) {
	        this.nombre = nombre;
	    }

	    public void setEdad(int edad) {
	        if (edad < 0) this.edad = 0;
	        else this.edad = edad;
	    }

	    public int getEdad() {
	        return edad;
	    }
	}

