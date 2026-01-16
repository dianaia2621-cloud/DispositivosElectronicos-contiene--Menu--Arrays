package gestion;

import java.util.Scanner;

public class Dispositivo {

	private String nombre;
	private String tipo;
	private double precio;
	private int consumo;
	private double peso;

	public Dispositivo() {

	}

	public Dispositivo(String nombreParam, String tipoParam, double precioParam, int consumoParam, double pesoParam)
	this.nombre = nombreParam;
    this.tipo = tipoParam;
    this.precio = precioParam;
    this.consumo = consumoParam;
    this.peso = pesoParam;

		{	
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getConsumo() {
		return consumo;
	}

	public void setConsumo(int consumo) {
		this.consumo = consumo;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public boolean esEficiente() {
		return consumo < 100;
	}

	public double indicePortabilidad() {
		return (consumo / 10.0) + (peso * 2);
	}

	@Override
	public String toString() {
	return "Dispositivo [nombre=" + nombre + ", tipo=" + tipo + ", precio=" + precio + ", consumo=" + consumo
				+ ", peso=" + peso + ", esEficiente=" + esEficiente() + ", indicePortabilidad=" + indicePortabilidad()+ "]";
	}
}

