package Modules;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sistema {
	private double tarifaNacional;
	private double tarifaInternacional;
	private double adicionalPorKG;
	private double adicionalPorKM;
	private double recargoExpress;
	private List<Cliente> lstClientes;
	private List<Envio> lstEnvios;
	public Sistema(double tarifaNacional, double tarifaInternacional, double adicionalPorKG, double adicionalPorKM, double recargoExpress) {
		super();
		this.tarifaNacional = tarifaNacional;
		this.tarifaInternacional = tarifaInternacional;
		this.adicionalPorKG = adicionalPorKG;
		this.adicionalPorKM = adicionalPorKM;
		this.recargoExpress = recargoExpress;
		lstClientes = new ArrayList<Cliente>();
		lstEnvios =  new ArrayList<Envio>();
	}
	
	public boolean agregarCliente(String nombre, String apellido, String email) {
		int id;
		
		if(lstClientes.size() == 0) {
			id = 1;
		} else {
			id = lstClientes.getLast().getId() + 1;
		}
		
		Cliente nuevo = new Cliente(id, nombre, apellido, email);
		return lstClientes.add(nuevo);
	}
	
	public Cliente traerCliente(String email) {
		Cliente aux = null;
		int i = 0;
		
		while(aux == null && i<lstClientes.size()) {
			if(lstClientes.get(i).getEmail().equals(email)) {
				aux = lstClientes.get(i);
			}
			
			i++;
		}
		
		return aux;
	}
	
	public boolean agregarEnvioNacional(String codigoTracking, Cliente remitente, Cliente destinatario, LocalDate fechaIngreso, String estado, boolean esExpress, double peso, String provincia, String codigoPostal) {
		int id;
		
		if(lstEnvios.size() == 0) {
			id = 1;
		} else {
			id = lstEnvios.getLast().getId() + 1;
		}
		
		EnvioNacional nuevo = new EnvioNacional(id, codigoTracking, remitente, destinatario, fechaIngreso, estado, esExpress, peso, provincia, codigoPostal);
		double costoFinal = nuevo.calcularCostoFinal(tarifaNacional, adicionalPorKG, recargoExpress);
		nuevo.setCostoFinal(costoFinal);
		
		return lstEnvios.add(nuevo);
	}
	
	public boolean agregarEnvioInternacional(String codigoTracking, Cliente remitente, Cliente destinatario, LocalDate fechaIngreso, String estado, boolean esExpress, double peso, String paisDestino, double distancia) {
		int id;
		
		if(lstEnvios.size() == 0) {
			id = 1;
		} else {
			id = lstEnvios.getLast().getId() + 1;
		}
		
		EnvioInternacional nuevo = new EnvioInternacional(id, codigoTracking, remitente, destinatario, fechaIngreso, estado, esExpress, peso, paisDestino, distancia);
		double costoFinal = nuevo.calcularCostoFinal(tarifaInternacional, adicionalPorKM, recargoExpress);
		nuevo.setCostoFinal(costoFinal);
		
		return lstEnvios.add(nuevo);
	}
	
	public List<Envio> traerEnvio(LocalDate fechaIngreso, String destino) {
		List<Envio> listaAux = new ArrayList<Envio>();
		
		for (Envio e : lstEnvios) {
			if(e.getFechaIngreso().equals(fechaIngreso)) {
				if(e instanceof EnvioNacional && ((EnvioNacional) e).getProvincia().equalsIgnoreCase(destino)) {
					listaAux.add(e);
				}
				
				if(e instanceof EnvioInternacional && ((EnvioInternacional) e).getPaisDestino().equalsIgnoreCase(destino)) {
					listaAux.add(e);
				}
			}
		}
		
		return listaAux;
	}
	
	public double calcularRecaudacion(LocalDate fechaIngreso, String destino) {
		double suma = 0;
		List<Envio> listaAux = new ArrayList<Envio>();
		listaAux = traerEnvio(fechaIngreso, destino);
		for (Envio e : listaAux) {
			suma = e.getCostoFinal() + suma;
		}
		
		return suma;
	}
	
	public List<Envio> getEnvios() {
		return lstEnvios;
	}
	
	public List<Cliente> getClientes() {
		return lstClientes;
	}

	@Override
	public String toString() {
		return "Sistema [tarifaNacional=" + tarifaNacional + ", tarifaInternacional=" + tarifaInternacional
				+ ", adicionalPorKG=" + adicionalPorKG + ", adicionalPorKM=" + adicionalPorKM + ", recargoExpress="
				+ recargoExpress + "]";
	}
}
