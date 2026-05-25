package com.example.CajeroAutomatico.dominio;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name= "CAJERO_INVENTARIO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CajeroInventario {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Integer id;
	private BigDecimal denominacion;
	private Integer cantidadesExistentes;
	
}
