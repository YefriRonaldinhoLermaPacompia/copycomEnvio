package com.example.copycombackyefri.repository;

import com.example.copycombackyefri.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<PedidoEntity, Long> {
    boolean existsByNumeroSerie(String numeroSerie);
    Optional<PedidoEntity> findByNumeroSerie(String numeroSerie);
}

