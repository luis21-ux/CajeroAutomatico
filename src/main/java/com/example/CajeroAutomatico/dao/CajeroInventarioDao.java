package com.example.CajeroAutomatico.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CajeroAutomatico.dominio.CajeroInventario;



public interface CajeroInventarioDao extends JpaRepository<CajeroInventario,Integer>{
	
	List<CajeroInventario> findAllByOrderByDenominacionDesc();
	
}
