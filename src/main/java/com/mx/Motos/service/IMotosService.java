package com.mx.Motos.service;

import java.util.List;

import com.mx.Motos.dominio.Motos;

public interface IMotosService {
	
	Motos guardar(Motos m);
	
	Motos editar (Motos m);
	
	Motos buscar(int id);
	
	void eliminar (int id);
	
	List<Motos> listar();

}
