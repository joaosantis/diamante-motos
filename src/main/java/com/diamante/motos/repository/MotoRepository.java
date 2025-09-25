package com.diamante.motos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.diamante.motos.model.Moto;

public interface MotoRepository extends JpaRepository<Moto, Long> {
}
