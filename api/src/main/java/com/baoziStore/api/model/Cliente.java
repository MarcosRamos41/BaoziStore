package com.baoziStore.api.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Cliente {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String nome;
 private LocalDate clienteDesde;
 public Long getId() {
	return id;
 }
 public void setId(Long id) {
	this.id = id;
 }
 public String getNome() {
	return nome;
 }
 public void setNome(String nome) {
	this.nome = nome;
 }
 public LocalDate getClienteDesde() {
	return clienteDesde;
 }
 public void setClienteDesde(LocalDate clienteDesde) {
	this.clienteDesde = clienteDesde;
 }
 

}
