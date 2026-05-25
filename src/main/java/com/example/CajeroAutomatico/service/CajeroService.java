package com.example.CajeroAutomatico.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.CajeroAutomatico.dao.CajeroInventarioDao;
import com.example.CajeroAutomatico.dao.RetirosDao;
import com.example.CajeroAutomatico.dominio.CajeroInventario;
import com.example.CajeroAutomatico.dominio.RetirosDominio;

@Service
public class CajeroService {

    @Autowired
    private CajeroInventarioDao inventarioDao;

    @Autowired
    private RetirosDao retirosDao;

    public Map<BigDecimal, Integer> retirar(BigDecimal monto, String nombre) {

        List<CajeroInventario> inventario =
                inventarioDao.findAllByOrderByDenominacionDesc();

        Map<BigDecimal, Integer> resultado = new LinkedHashMap<>();

        BigDecimal restante = monto;

        StringBuilder detalle = new StringBuilder();

        for (CajeroInventario item : inventario) {

            BigDecimal denominacion = item.getDenominacion();
            int disponibles = item.getCantidadesExistentes();

            int usados = 0;

            while (restante.compareTo(denominacion) >= 0 && disponibles > 0) {
                restante = restante.subtract(denominacion);
                disponibles--;
                usados++;
            }

            if (usados > 0) {
                resultado.put(denominacion, usados);

                detalle.append(denominacion)
                       .append(" x ")
                       .append(usados)
                       .append(" | ");

                item.setCantidadesExistentes(disponibles);
                inventarioDao.save(item);
            }
        }

        if (restante.compareTo(BigDecimal.ZERO) != 0) {
            throw new RuntimeException("No se puede dispensar el monto exacto");
        }

        
        RetirosDominio retiro = new RetirosDominio();
        retiro.setNombre(nombre);
        retiro.setMontoRetiro(monto);
        retiro.setDetalleRetiro(detalle.toString());

        retirosDao.save(retiro);

        return resultado;
    }

    
    public List<CajeroInventario> listarInventario() {
        return inventarioDao.findAllByOrderByDenominacionDesc();
    }
}
