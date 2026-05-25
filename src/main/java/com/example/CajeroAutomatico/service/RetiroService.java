package com.example.CajeroAutomatico.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CajeroAutomatico.dao.RetirosDao;
import com.example.CajeroAutomatico.dominio.RetirosDominio;

@Service
public class RetiroService{
	
	@Autowired
	private RetirosDao dao;
	
	
	public List<RetirosDominio> listar(){
		
		return dao.findAll();
		
	}
	
	public RetirosDominio guardar(RetirosDominio retD) {
		return dao.save(retD);
	}
	
	public void  eliminar(int id) {
		dao.deleteById(id);
		
		
		
	}

}
