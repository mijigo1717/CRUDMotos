package com.mx.Motos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Motos.dao.IMotosDao;
import com.mx.Motos.dominio.Motos;

@Service
public class MotosService implements IMotosService{
	
	@Autowired
	private IMotosDao dao;
	
	
	@Override
	public Motos guardar(Motos m) {
		return dao.save(m);
	}

	@Override
	public Motos editar(Motos m) {
		return dao.save(m);
	}

	@Override
	public Motos buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
		
	}

	@Override
	public List<Motos> listar() {
		return (List<Motos>) dao.findAll();
	}

}
