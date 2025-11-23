package com.example.copycombackyefri.controller;

import com.example.copycombackyefri.dto.TrabajadorDTO;
import com.example.copycombackyefri.dto.TrabajadorRequestDTO;
import com.example.copycombackyefri.service.TrabajadorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trabajadores")
public class TrabajadorController {


    private final TrabajadorService trabajadorService;

    public TrabajadorController(TrabajadorService trabajadorService) {
        this.trabajadorService = trabajadorService;
    }

    @GetMapping
    public ResponseEntity<List<TrabajadorDTO>> getAllTrabajadores() {
        List<TrabajadorDTO> trabajadores = trabajadorService.findAll();
        return ResponseEntity.ok(trabajadores);
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<TrabajadorDTO>> getAllTrabajadoresPaginados(Pageable pageable) {
        Page<TrabajadorDTO> trabajadores = trabajadorService.findAll(pageable);
        return ResponseEntity.ok(trabajadores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrabajadorDTO> getTrabajadorById(@PathVariable Long id) {
        TrabajadorDTO trabajador = trabajadorService.findById(id);
        return ResponseEntity.ok(trabajador);
    }

    @GetMapping("/dni/{dni}")
    public ResponseEntity<TrabajadorDTO> getTrabajadorByDni(@PathVariable String dni) {
        TrabajadorDTO trabajador = trabajadorService.findByDni(dni);
        return ResponseEntity.ok(trabajador);
    }

    @PostMapping
    public ResponseEntity<TrabajadorDTO> createTrabajador(@Valid @RequestBody TrabajadorRequestDTO trabajadorRequestDTO) {
        TrabajadorDTO nuevoTrabajador = trabajadorService.create(trabajadorRequestDTO);
        return new ResponseEntity<>(nuevoTrabajador, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrabajadorDTO> updateTrabajador(
            @PathVariable Long id,
            @Valid @RequestBody TrabajadorRequestDTO trabajadorRequestDTO) {
        TrabajadorDTO trabajadorActualizado = trabajadorService.update(id, trabajadorRequestDTO);
        return ResponseEntity.ok(trabajadorActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrabajador(@PathVariable Long id) {
        trabajadorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
