package Principal;

public class Producto {

	    private String codigo;
	    private String nombre;
	    private double precio;
	    private int stock;

	    public void setCodigo(String codigo) { this.codigo = codigo; }
	    public void setNombre(String nombre) { this.nombre = nombre; }

	    public void setPrecio(double precio) {
	        if (precio > 0) this.precio = precio;
	    }

	    public void setStock(int stock) {
	        if (stock >= 0) this.stock = stock;
	    }

	    public void vender(int cantidad) {
	        if (cantidad <= stock) stock -= cantidad;
	    }
	}

