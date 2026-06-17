package Modules;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Envio {
	protected int id;
	protected String codigoTracking;
	protected Cliente remitente;
	protected Cliente destinatario;
	protected LocalDate fechaIngreso;
	protected String estado;
	protected boolean esExpress;
	protected double peso;
	protected double costoFinal;
	
	public Envio(int id, String codigoTracking, Cliente remitente, Cliente destinatario, LocalDate fechaIngreso,
			String estado, boolean esExpress, double peso) {
		super();
		this.id = id;
		setCodigoTracking(codigoTracking);;
		this.remitente = remitente;
		this.destinatario = destinatario;
		this.fechaIngreso = fechaIngreso;
		this.estado = estado;
		this.esExpress = esExpress;
		this.peso = peso;
		this.costoFinal = 0;
	}
	
	public abstract double calcularCostoFinal(double tarifa, double adicional, double recargoExpress);
	
	public boolean validarCodigoTracking(String codigo) {
		int[] multiplicadores = {8,6,4,2,3,5,9,7}; 
		String codigoNumerico = codigo.substring(2,10);
		int suma = 0;
		for (int i = 0; i<codigoNumerico.length(); i++) {
			int digito = Character.getNumericValue(codigoNumerico.charAt(i));
			suma = (digito * multiplicadores[i]) + suma;
		}
		
		int resto = suma % 11;
		int digitoCalculado = 0;
		
		if(11 - resto == 10) {
			digitoCalculado = 0;
		} else if(11 - resto == 11) {
			digitoCalculado = 5;
		} else if(11 - resto >= 1 && 11 - resto <= 9) {
			digitoCalculado = 11 - resto;
		}
		
		int digitoCodigo = Character.getNumericValue(codigo.charAt(10));
		
		return digitoCodigo == digitoCalculado; 
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodigoTracking() {
		return codigoTracking;
	}

	public void setCodigoTracking(String codigoTracking) {
	    if(!validarCodigoTracking(codigoTracking)) {
	        throw new IllegalArgumentException("Codigo Tracking invalido");
	    }

	    this.codigoTracking = codigoTracking;
	}

	public Cliente getRemitente() {
		return remitente;
	}

	public void setRemitente(Cliente remitente) {
		this.remitente = remitente;
	}

	public Cliente getDestinatario() {
		return destinatario;
	}

	public void setDestinatario(Cliente destinatario) {
		this.destinatario = destinatario;
	}

	public LocalDate getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(LocalDate fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public boolean isEsExpress() {
		return esExpress;
	}

	public void setEsExpress(boolean esExpress) {
		this.esExpress = esExpress;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public double getCostoFinal() {
		return costoFinal;
	}

	public void setCostoFinal(double costoFinal) {
		this.costoFinal = costoFinal;
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigoTracking, Double.valueOf(costoFinal), destinatario, Boolean.valueOf(esExpress),
				estado, fechaIngreso, Integer.valueOf(id), Double.valueOf(peso), remitente);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Envio other = (Envio) obj;
		return Objects.equals(codigoTracking, other.codigoTracking)
				&& Double.doubleToLongBits(costoFinal) == Double.doubleToLongBits(other.costoFinal)
				&& Objects.equals(destinatario, other.destinatario) && esExpress == other.esExpress
				&& Objects.equals(estado, other.estado) && Objects.equals(fechaIngreso, other.fechaIngreso)
				&& id == other.id && Double.doubleToLongBits(peso) == Double.doubleToLongBits(other.peso)
				&& Objects.equals(remitente, other.remitente);
	}

	@Override
	public String toString() {
		return "id=" + id + ", codigoTracking=" + codigoTracking + ", remitente=" + remitente + ", destinatario="
				+ destinatario + ", fechaIngreso=" + fechaIngreso + ", estado=" + estado + ", esExpress=" + esExpress
				+ ", peso=" + peso + ", costoFinal=" + costoFinal;
	}
	
	
}
