package com.example.copycombackyefri.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.copycombackyefri.dto.PedidoDTO;
import com.example.copycombackyefri.dto.PedidoRequestDTO;
import com.example.copycombackyefri.entity.ClienteEntity;
import com.example.copycombackyefri.entity.PedidoEntity;
import com.example.copycombackyefri.entity.TrabajadorEntity;
import com.example.copycombackyefri.mapper.PedidoMapper;
import com.example.copycombackyefri.repository.ClienteRepository;
import com.example.copycombackyefri.repository.PedidoRepository;
import com.example.copycombackyefri.repository.TrabajadorRepository;
import com.example.copycombackyefri.service.PedidoService;

@Service
@Transactional
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final ClienteRepository clienteRepository;
    private final TrabajadorRepository trabajadorRepository;

    public PedidoServiceImpl(
            PedidoRepository pedidoRepository,
            PedidoMapper pedidoMapper,
            ClienteRepository clienteRepository,
            TrabajadorRepository trabajadorRepository) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoMapper = pedidoMapper;
        this.clienteRepository = clienteRepository;
        this.trabajadorRepository = trabajadorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoDTO> findAll() {
        return pedidoRepository.findAll().stream()
                .map(pedidoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PedidoDTO> findAll(Pageable pageable) {
        return pedidoRepository.findAll(pageable)
                .map(pedidoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public PedidoDTO findById(Long id) {
        PedidoEntity pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pedido con ID " + id + " no encontrado"));
        return pedidoMapper.toDto(pedido);
    }

    @Override
    @Transactional(readOnly = true)
    public PedidoDTO findByNumeroSerie(String numeroSerie) {
        PedidoEntity pedido = pedidoRepository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> new NoSuchElementException("Pedido con número de serie " + numeroSerie + " no encontrado"));
        return pedidoMapper.toDto(pedido);
    }

    @Override
    public PedidoDTO create(PedidoRequestDTO pedidoRequestDTO) {
        // Validar que el número de serie no exista
        if (pedidoRepository.existsByNumeroSerie(pedidoRequestDTO.getNumeroSerie())) {
            throw new IllegalArgumentException("Ya existe un pedido con el número de serie: " + pedidoRequestDTO.getNumeroSerie());
        }

        // Validar que el cliente exista
        ClienteEntity cliente = clienteRepository.findById(pedidoRequestDTO.getClienteId())
                .orElseThrow(() -> new NoSuchElementException("Cliente con ID " + pedidoRequestDTO.getClienteId() + " no encontrado"));

        // Validar que el trabajador exista
        TrabajadorEntity trabajador = trabajadorRepository.findById(pedidoRequestDTO.getTrabajadorId())
                .orElseThrow(() -> new NoSuchElementException("Trabajador con ID " + pedidoRequestDTO.getTrabajadorId() + " no encontrado"));

        // Crear la entidad desde el DTO
        PedidoEntity pedido = pedidoMapper.toEntity(pedidoRequestDTO);
        
        // Asignar relaciones
        pedido.setCliente(cliente);
        pedido.setTrabajador(trabajador);
        
        // Asignar fecha de pedido si no se proporciona
        if (pedido.getFechaPedido() == null) {
            pedido.setFechaPedido(LocalDateTime.now());
        }
        
        // Asignar estado por defecto si no se proporciona
        if (pedido.getEstado() == null || pedido.getEstado().isEmpty()) {
            pedido.setEstado("PENDIENTE");
        }
        
        // Calcular subtotal y total (se llama automáticamente en @PrePersist, pero lo hacemos manualmente también)
        pedido.calcularSubtotal();
        
        PedidoEntity pedidoGuardado = pedidoRepository.save(pedido);
        return pedidoMapper.toDto(pedidoGuardado);
    }

    @Override
    public PedidoDTO update(Long id, PedidoRequestDTO pedidoRequestDTO) {
        PedidoEntity pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pedido con ID " + id + " no encontrado"));

        // Validar que el número de serie no esté en uso por otro pedido
        if (!pedido.getNumeroSerie().equals(pedidoRequestDTO.getNumeroSerie())) {
            if (pedidoRepository.existsByNumeroSerie(pedidoRequestDTO.getNumeroSerie())) {
                throw new IllegalArgumentException("Ya existe otro pedido con el número de serie: " + pedidoRequestDTO.getNumeroSerie());
            }
        }

        // Validar que el cliente exista (si cambió)
        if (!pedido.getCliente().getId().equals(pedidoRequestDTO.getClienteId())) {
            ClienteEntity cliente = clienteRepository.findById(pedidoRequestDTO.getClienteId())
                    .orElseThrow(() -> new NoSuchElementException("Cliente con ID " + pedidoRequestDTO.getClienteId() + " no encontrado"));
            pedido.setCliente(cliente);
        }

        // Validar que el trabajador exista (si cambió)
        if (!pedido.getTrabajador().getId().equals(pedidoRequestDTO.getTrabajadorId())) {
            TrabajadorEntity trabajador = trabajadorRepository.findById(pedidoRequestDTO.getTrabajadorId())
                    .orElseThrow(() -> new NoSuchElementException("Trabajador con ID " + pedidoRequestDTO.getTrabajadorId() + " no encontrado"));
            pedido.setTrabajador(trabajador);
        }

        // Actualizar campos del DTO
        pedidoMapper.updateEntityFromDto(pedidoRequestDTO, pedido);
        
        // Recalcular subtotal y total
        pedido.calcularSubtotal();
        
        PedidoEntity pedidoActualizado = pedidoRepository.save(pedido);
        return pedidoMapper.toDto(pedidoActualizado);
    }

    @Override
    public void delete(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new NoSuchElementException("Pedido con ID " + id + " no encontrado");
        }
        pedidoRepository.deleteById(id);
    }
}

