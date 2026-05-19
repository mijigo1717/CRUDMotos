package com.mx.Motos.dominio;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;



@Entity
@Table(name="MOTOS_DB")
public class Motos {
	
	@Id
	@Column(name = "ID_MOTOS")
	private int id;
	@Column(name="MARCA")
	private String marca;
	@Column(name="MODELO")
	private String modelo;
	@Column(name="CC")
	private int cc;
	@Column(name="PRECIO")
	private double precio;

	
	public Motos(int id, String marca, String modelo, int cc, double precio) {


		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.cc = cc;
		this.precio = precio;
	}

	public Motos() {

	}

	@Override
	public String toString() {
		return "Motos [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", cc=" + cc + ", precio=" + precio
				+ "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getCc() {
		return cc;
	}

	public void setCc(int cc) {
		this.cc = cc;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	
	

}
