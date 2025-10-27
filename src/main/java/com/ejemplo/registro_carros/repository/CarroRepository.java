package com.ejemplo.registro_carros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.registro_carros.entity.Carro;

public interface CarroRepository extends JpaRepository<Carro, Long> {
}
