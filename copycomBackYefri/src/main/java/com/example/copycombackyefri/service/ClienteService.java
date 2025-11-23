package com.example.copycombackyefri.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.copycombackyefri.dto.ClienteDTO;
import com.example.copycombackyefri.dto.ClienteRequestDTO;

public interface ClienteService {
    List<ClienteDTO> findAll();
    Page<ClienteDTO> findAll(Pageable pageable);
    ClienteDTO findById(Long id);
    ClienteDTO findByDni(String dni);
    ClienteDTO create(ClienteRequestDTO clienteDTO);
    ClienteDTO update(Long id, ClienteRequestDTO clienteDTO);
    void delete(Long id);
}
