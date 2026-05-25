package com.example.CajeroAutomatico.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CajeroAutomatico.dominio.RetirosDominio;

public interface RetirosDao extends JpaRepository<RetirosDominio, Integer>{

	
}
