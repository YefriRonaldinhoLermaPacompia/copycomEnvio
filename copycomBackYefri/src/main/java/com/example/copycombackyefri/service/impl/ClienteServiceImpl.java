package com.example.copycombackyefri.service.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.copycombackyefri.dto.ClienteDTO;
import com.example.copycombackyefri.dto.ClienteRequestDTO;
import com.example.copycombackyefri.entity.ClienteEntity;
import com.example.copycombackyefri.mapper.ClienteMapper;
import com.example.copycombackyefri.repository.ClienteRepository;
import com.example.copycombackyefri.service.ClienteService;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return clienteRepository.findAll().stream()
                .map(clienteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClienteDTO> findAll(Pageable pageable) {
        return clienteRepository.findAll(pageable)
                .map(clienteMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        ClienteEntity cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cliente con ID " + id + " no encontrado"));
        return clienteMapper.toDto(cliente);
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteDTO findByDni(String dni) {
        ClienteEntity cliente = clienteRepository.findByDni(dni)
                .orElseThrow(() -> new NoSuchElementException("Cliente con DNI " + dni + " no encontrado"));
        return clienteMapper.toDto(cliente);
    }

    @Override
    public ClienteDTO create(ClienteRequestDTO clienteRequestDTO) {
        // Validar que el DNI no exista
        if (clienteRepository.existsByDni(clienteRequestDTO.getDni())) {
            throw new IllegalArgumentException("Ya existe un cliente con el DNI: " + clienteRequestDTO.getDni());
        }

        // Validar que el RUC no exista (si se proporciona)
        if (clienteRequestDTO.getRuc() != null && !clienteRequestDTO.getRuc().isEmpty()) {
            if (clienteRepository.existsByRuc(clienteRequestDTO.getRuc())) {
                throw new IllegalArgumentException("Ya existe un cliente con el RUC: " + clienteRequestDTO.getRuc());
            }
        }

        // Validar que el correo no exista
        if (clienteRepository.existsByCorreo(clienteRequestDTO.getCorreo())) {
            throw new IllegalArgumentException("Ya existe un cliente con el correo: " + clienteRequestDTO.getCorreo());
        }

        ClienteEntity cliente = clienteMapper.toEntity(clienteRequestDTO);
        ClienteEntity clienteGuardado = clienteRepository.save(cliente);
        return clienteMapper.toDto(clienteGuardado);
    }

    @Override
    public ClienteDTO update(Long id, ClienteRequestDTO clienteRequestDTO) {
        ClienteEntity cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cliente con ID " + id + " no encontrado"));

        // Validar que el DNI no esté en uso por otro cliente
        if (!cliente.getDni().equals(clienteRequestDTO.getDni())) {
            if (clienteRepository.existsByDni(clienteRequestDTO.getDni())) {
                throw new IllegalArgumentException("Ya existe otro cliente con el DNI: " + clienteRequestDTO.getDni());
            }
        }

        // Validar que el RUC no esté en uso por otro cliente (si se proporciona)
        if (clienteRequestDTO.getRuc() != null && !clienteRequestDTO.getRuc().isEmpty()) {
            if (cliente.getRuc() == null || !cliente.getRuc().equals(clienteRequestDTO.getRuc())) {
                if (clienteRepository.existsByRuc(clienteRequestDTO.getRuc())) {
                    throw new IllegalArgumentException("Ya existe otro cliente con el RUC: " + clienteRequestDTO.getRuc());
                }
            }
        }

        // Validar que el correo no esté en uso por otro cliente
        if (!cliente.getCorreo().equals(clienteRequestDTO.getCorreo())) {
            if (clienteRepository.existsByCorreo(clienteRequestDTO.getCorreo())) {
                throw new IllegalArgumentException("Ya existe otro cliente con el correo: " + clienteRequestDTO.getCorreo());
            }
        }

        clienteMapper.updateEntityFromDto(clienteRequestDTO, cliente);
        ClienteEntity clienteActualizado = clienteRepository.save(cliente);
        return clienteMapper.toDto(clienteActualizado);
    }

    @Override
    public void delete(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new NoSuchElementException("Cliente con ID " + id + " no encontrado");
        }
        clienteRepository.deleteById(id);
    }
}
