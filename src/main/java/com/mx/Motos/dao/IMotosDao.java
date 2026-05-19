package com.mx.Motos.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Motos.dominio.Motos;


@Repository
public interface IMotosDao extends CrudRepository<Motos, Integer>{

}
