package com.cancha.auth.repository;

import com.cancha.auth.model.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acesso às contas de Administrador. */
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {}
