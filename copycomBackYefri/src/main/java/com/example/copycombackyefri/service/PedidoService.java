package com.example.copycombackyefri.service;

import com.example.copycombackyefri.dto.PedidoDTO;
import com.example.copycombackyefri.dto.PedidoRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PedidoService {
    List<PedidoDTO> findAll();
    Page<PedidoDTO> findAll(Pageable pageable);
    PedidoDTO findById(Long id);
    PedidoDTO findByNumeroSerie(String numeroSerie);
    PedidoDTO create(PedidoRequestDTO pedidoRequestDTO);
    PedidoDTO update(Long id, PedidoRequestDTO pedidoRequestDTO);
    void delete(Long id);
}

