package com.mx.Motos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.mx.Motos.dominio.Motos;
import com.mx.Motos.service.IMotosService;

@RestController
@RequestMapping(path = "api/Motos")
public class MotosController {
	
	@Autowired
	private IMotosService service;
	
	
	//  http://localhost:8001/api/Motos/listar
	@GetMapping(value = "listar")
	public List<Motos>listar(){
		return service.listar();
	}
	
	//  http://localhost:8001/api/Motos/guardar
	@PostMapping(value = "guardar")
	public Motos guardar(@RequestBody Motos m) {
		return service.guardar(m);
	}
	
	//URL: http://localhost:8001/api/Motos/editar - PUT
	@PutMapping(value = "editar")
	public Motos editar (@RequestBody Motos m) {
		return service.editar(m);
	}
	
	//URL: http://localhost:8001/api/Motos/eliminar/1 - DELETE
	@DeleteMapping(value = "eliminar/{id}") 
	//@PathVariable obtien el valor directamente de la url de la peticion
	public void eliminar(@PathVariable int id){
		service.eliminar(id);
	}
	
	
	//http://localhost:8001/api/Motos/buscar/1
	@GetMapping (value="buscar/{id}")
	public Motos buscar(@PathVariable int id) {
		return service.buscar(id);
	}
	
}
