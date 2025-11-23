package com.example.copycombackyefri.repository;

import com.example.copycombackyefri.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
    boolean existsByDni(String dni);
    boolean existsByRuc(String ruc);
    boolean existsByCorreo(String correo);
    Optional<ClienteEntity> findByDni(String dni);
}
