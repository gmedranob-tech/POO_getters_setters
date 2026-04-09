package Principal;

public class CuantaBancaria {
	
	    private String titular;
	    private double saldo;
	    private int pin;

	    public void setTitular(String titular) { this.titular = titular; }
	    public void setSaldo(double saldo) { this.saldo = saldo; }
	    public void setPin(int pin) { this.pin = pin; }

	    public void retirar(double monto, int pinIngresado) {
	        if (pinIngresado == pin && monto <= saldo) {
	            saldo -= monto;
	            System.out.println("Retiro exitoso");
	        } else {
	            System.out.println("Error en retiro");
	        }
	    }
	}


