package com.example.CajeroAutomatico.dominio;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name= "RETIROS_DB")
@Data
public class RetirosDominio {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nombre;
	private BigDecimal montoRetiro;
	
	 private String detalleRetiro;
	@CreationTimestamp
	private LocalDateTime fechaRetiro;
	
	

}
