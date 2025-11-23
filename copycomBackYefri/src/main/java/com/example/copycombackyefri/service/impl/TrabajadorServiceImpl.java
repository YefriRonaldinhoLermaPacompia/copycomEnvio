package com.example.copycombackyefri.service.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.copycombackyefri.dto.TrabajadorDTO;
import com.example.copycombackyefri.dto.TrabajadorRequestDTO;
import com.example.copycombackyefri.entity.TrabajadorEntity;
import com.example.copycombackyefri.mapper.TrabajadorMapper;
import com.example.copycombackyefri.repository.TrabajadorRepository;
import com.example.copycombackyefri.service.TrabajadorService;

@Service
@Transactional
public class TrabajadorServiceImpl implements TrabajadorService {

    private final TrabajadorRepository trabajadorRepository;
    private final TrabajadorMapper trabajadorMapper;

    public TrabajadorServiceImpl(TrabajadorRepository trabajadorRepository, TrabajadorMapper trabajadorMapper) {
        this.trabajadorRepository = trabajadorRepository;
        this.trabajadorMapper = trabajadorMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrabajadorDTO> findAll() {
        return trabajadorRepository.findAll().stream()
                .map(trabajadorMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TrabajadorDTO> findAll(Pageable pageable) {
        return trabajadorRepository.findAll(pageable)
                .map(trabajadorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public TrabajadorDTO findById(Long id) {
        TrabajadorEntity trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Trabajador con ID " + id + " no encontrado"));
        return trabajadorMapper.toDto(trabajador);
    }

    @Override
    @Transactional(readOnly = true)
    public TrabajadorDTO findByDni(String dni) {
        TrabajadorEntity trabajador = trabajadorRepository.findByDni(dni)
                .orElseThrow(() -> new NoSuchElementException("Trabajador con DNI " + dni + " no encontrado"));
        return trabajadorMapper.toDto(trabajador);
    }

    @Override
    public TrabajadorDTO create(TrabajadorRequestDTO trabajadorRequestDTO) {
        // Validar que el DNI no exista
        if (trabajadorRepository.existsByDni(trabajadorRequestDTO.getDni())) {
            throw new IllegalArgumentException("Ya existe un trabajador con el DNI: " + trabajadorRequestDTO.getDni());
        }

        // Validar que el correo no exista
        if (trabajadorRepository.existsByCorreo(trabajadorRequestDTO.getCorreo())) {
            throw new IllegalArgumentException("Ya existe un trabajador con el correo: " + trabajadorRequestDTO.getCorreo());
        }

        TrabajadorEntity trabajador = trabajadorMapper.toEntity(trabajadorRequestDTO);
        TrabajadorEntity trabajadorGuardado = trabajadorRepository.save(trabajador);
        return trabajadorMapper.toDto(trabajadorGuardado);
    }

    @Override
    public TrabajadorDTO update(Long id, TrabajadorRequestDTO trabajadorRequestDTO) {
        TrabajadorEntity trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Trabajador con ID " + id + " no encontrado"));

        // Validar que el DNI no esté en uso por otro trabajador
        if (!trabajador.getDni().equals(trabajadorRequestDTO.getDni())) {
            if (trabajadorRepository.existsByDni(trabajadorRequestDTO.getDni())) {
                throw new IllegalArgumentException("Ya existe otro trabajador con el DNI: " + trabajadorRequestDTO.getDni());
            }
        }

        // Validar que el correo no esté en uso por otro trabajador
        if (!trabajador.getCorreo().equals(trabajadorRequestDTO.getCorreo())) {
            if (trabajadorRepository.existsByCorreo(trabajadorRequestDTO.getCorreo())) {
                throw new IllegalArgumentException("Ya existe otro trabajador con el correo: " + trabajadorRequestDTO.getCorreo());
            }
        }

        trabajadorMapper.updateEntityFromDto(trabajadorRequestDTO, trabajador);
        TrabajadorEntity trabajadorActualizado = trabajadorRepository.save(trabajador);
        return trabajadorMapper.toDto(trabajadorActualizado);
    }

    @Override
    public void delete(Long id) {
        if (!trabajadorRepository.existsById(id)) {
            throw new NoSuchElementException("Trabajador con ID " + id + " no encontrado");
        }
        trabajadorRepository.deleteById(id);
    }
}

