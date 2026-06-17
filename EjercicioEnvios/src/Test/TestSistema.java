package Test;

import java.time.LocalDate;

import Modules.Sistema;

public class TestSistema {
	public static void main(String[] args) {
		System.out.println("1)");
		Sistema s = new Sistema(20000, 50000, 100, 50, 10000);
		System.out.println(s + "\n");
		
		System.out.println("2)");
		s.agregarCliente("Juan Carlos", "Rossi", "jcrossi@gmail.com");
		s.agregarCliente("Maria", "Fernandez", "mariafernandez@gmail.com");
		s.agregarCliente("Santiago", "Gomez", "santiagogomez10@gmail.com");
		s.agregarCliente("Ana Laura", "Benitez", "anabenitez92@gmail.com");
		s.agregarCliente("Agustin", "Mancini", "agustinmancini3@gmail.com");
		System.out.println(s.getClientes() + "\n");
		
		System.out.println("3)");
		System.out.println(s.traerCliente("agustinmancini3@gmail.com") + "\n");
		
		try {
			System.out.println("4)");
			s.agregarEnvioInternacional("CP473124829AR", s.traerCliente("jcrossi@gmail.com"), s.traerCliente("mariafernandez@gmail.com"), LocalDate.of(2026, 05, 26), "Enviado", false, 4, "Uruguay", 230);
			s.agregarEnvioInternacional("CP918273640AR", s.traerCliente("santiagogomez10@gmail.com"), s.traerCliente("mariafernandez@gmail.com"), LocalDate.of(2026, 05, 26), "Enviado", false, 3, "Uruguay", 300);
			s.agregarEnvioInternacional("EE837462515AR", s.traerCliente("mariafernandez@gmail.com"), s.traerCliente("anabenitez92@gmail.com"), LocalDate.of(2026, 05, 26), "Enviado", true, 1, "Brasil", 2350);
		
			s.agregarEnvioNacional("CP554433224AR", s.traerCliente("santiagogomez10@gmail.com"), s.traerCliente("jcrossi@gmail.com"), LocalDate.of(2026, 05, 26), "Enviado", false, 1.5, "Cordoba", "5000");
			s.agregarEnvioNacional("EE102938478AR", s.traerCliente("jcrossi@gmail.com"), s.traerCliente("agustinmancini3@gmail.com"), LocalDate.of(2026, 05, 26), "Entregado", true, 2, "Buenos Aires", "1870");
			s.agregarEnvioNacional("EE123456785AR", s.traerCliente("agustinmancini3@gmail.com"), s.traerCliente("jcrossi@gmail.com"), LocalDate.of(2026, 05, 26), "Entregado", true, 2.5, "Cordoba", "5000");
			System.out.println(s.getEnvios() + "\n");
		} catch (Exception e) {
			// TODO: handle exception
			System.err.println(e.getMessage());
		}
		
		
		System.out.println("5)");
		System.out.println(s.traerEnvio(LocalDate.of(2026, 05, 26), "Cordoba") + "\n");
		
		System.out.println("6)");
		System.out.println(s.calcularRecaudacion(LocalDate.of(2026, 05, 26), "Cordoba") + "\n");
		
		System.out.println("7)");
		try {
			s.agregarEnvioInternacional("CP473124827AR", s.traerCliente("jcrossi@gmail.com"), s.traerCliente("mariafernandez@gmail.com"), LocalDate.of(2026, 05, 26), "Enviado", false, 4, "Uruguay", 230);
		} catch (Exception e) {
			// TODO: handle exception
			System.err.println(e.getMessage());
		}
	}
}
