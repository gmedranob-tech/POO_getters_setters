package Principal;

public class Factura {
  
	private int cantidad;
    private double precioUnitario;

    public void setCantidad(int cantidad) {
        if (cantidad > 0)
            this.cantidad = cantidad;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario > 0)
            this.precioUnitario = precioUnitario;
    }

    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    public void mostrarFactura() {
        System.out.println("Total: " + calcularTotal());
    }
}

