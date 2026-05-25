package com.example.CajeroAutomatico.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CajeroAutomatico.dominio.RetirosDominio;
import com.example.CajeroAutomatico.service.RetiroService;

@RestController
@RequestMapping("retiros")
public class RetiroController {

    @Autowired
    private RetiroService retiroService;

    
    @GetMapping
    public List<RetirosDominio> listar() {
        return retiroService.listar();
    }

    
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        retiroService.eliminar(id);
    }
}
