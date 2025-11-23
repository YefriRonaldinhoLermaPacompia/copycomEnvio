package com.example.copycombackyefri.repository;

import com.example.copycombackyefri.entity.TrabajadorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TrabajadorRepository extends JpaRepository<TrabajadorEntity, Long> {
    boolean existsByDni(String dni);
    boolean existsByCorreo(String correo);
    Optional<TrabajadorEntity> findByDni(String dni);
}
