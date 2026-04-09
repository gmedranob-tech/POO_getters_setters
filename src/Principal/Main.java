package Principal;

public class Main {

	public static void main(String[] args) {
	

		        Persona p = new Persona();
		        p.setNombre("Gaby");
		        p.setEdad(-5);
		        System.out.println("Edad: " + p.getEdad());

		        Producto prod = new Producto();
		        prod.setCodigo("P01");
		        prod.setNombre("Laptop");
		        prod.setPrecio(5000);
		        prod.setStock(10);
		        prod.vender(3);

		        CuantaBancaria cuenta = new CuantaBancaria();
		        cuenta.setTitular("Gaby");
		        cuenta.setSaldo(1000);
		        cuenta.setPin(1234);
		        cuenta.retirar(200, 1234);

		        Curso curso = new Curso();
		        curso.setNota1(80);
		        curso.setNota2(70);
		        curso.setNota3(60);
		        System.out.println(curso.estado());

		        Estudiante est = new Estudiante();
		        est.setPromedio(90);
		        System.out.println(est.esBecado());

		        Termometro t = new Termometro();
		        t.setCelsius(25);
		        System.out.println(t.getFahrenheit());

		        Reloj r = new Reloj();
		        r.setHora(14);
		        r.setMinuto(30);
		        r.setSegundo(45);
		        System.out.println(r.mostrarHora());

		        Contacto c = new Contacto();
		        c.setNombre("Juan");
		        c.setTelefono("12345678");
		        c.setEmail("correo@gmail.com");
		        c.mostrarContacto();

		        Jugador j = new Jugador();
		        j.actualizarPuntaje(200);

		        Factura f = new Factura();
		        f.setCantidad(2);
		        f.setPrecioUnitario(50);
		        f.mostrarFactura();
		    }	

	}


