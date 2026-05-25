package com.example.CajeroAutomatico.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CajeroAutomatico.dao.CajeroInventarioDao;
import com.example.CajeroAutomatico.dominio.CajeroInventario;
import com.example.CajeroAutomatico.service.CajeroService;

@RestController
@RequestMapping("inventario")
public class CajeroInventarioController {

    @Autowired
    private CajeroInventarioDao dao;
    @Autowired
    private CajeroService service;

    
    @PostMapping("/retirar")
    public Map<BigDecimal, Integer> retirar(
            @RequestParam BigDecimal monto,
            @RequestParam String nombre) {

        return service.retirar(monto, nombre);
    }
    @GetMapping
    public List<CajeroInventario> listar() {
        return dao.findAllByOrderByDenominacionDesc();
    }


    
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        dao.deleteById(id);
    }

    
    @PostMapping("reset")
    public void reset() {

        dao.deleteAll();

        dao.save(new CajeroInventario(null, new BigDecimal("1000"), 2));
        dao.save(new CajeroInventario(null, new BigDecimal("500"), 5));
        dao.save(new CajeroInventario(null, new BigDecimal("200"), 10));
        dao.save(new CajeroInventario(null, new BigDecimal("100"), 20));
        dao.save(new CajeroInventario(null, new BigDecimal("50"), 30));
        dao.save(new CajeroInventario(null, new BigDecimal("20"), 40));
        dao.save(new CajeroInventario(null, new BigDecimal("10"), 50));
        dao.save(new CajeroInventario(null, new BigDecimal("5"), 100));
        dao.save(new CajeroInventario(null, new BigDecimal("2"), 200));
        dao.save(new CajeroInventario(null, new BigDecimal("1"), 300));
        dao.save(new CajeroInventario(null, new BigDecimal("0.50"), 100));
    }
}