package com.example.copycombackyefri.service;

import com.example.copycombackyefri.dto.TrabajadorDTO;
import com.example.copycombackyefri.dto.TrabajadorRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TrabajadorService {
    List<TrabajadorDTO> findAll();
    Page<TrabajadorDTO> findAll(Pageable pageable);
    TrabajadorDTO findById(Long id);
    TrabajadorDTO findByDni(String dni);
    TrabajadorDTO create(TrabajadorRequestDTO trabajadorDTO);
    TrabajadorDTO update(Long id, TrabajadorRequestDTO trabajadorDTO);
    void delete(Long id);
}
