package com.jordipatuel.frasescelebres.controller.rest;

import com.jordipatuel.frasescelebres.config.Config;
import com.jordipatuel.frasescelebres.dto.FraseCreateDTO;
import com.jordipatuel.frasescelebres.dto.FraseDTO;
import com.jordipatuel.frasescelebres.service.FraseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(Config.API_URL + "/frases")
public class FraseController {

    private final FraseService fraseService;

    public FraseController(FraseService fraseService) {
        this.fraseService = fraseService;
    }

    @GetMapping
    public ResponseEntity<Page<FraseDTO>> getAll(Pageable pageable) {
        return ResponseEntity.ok(fraseService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FraseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(fraseService.getById(id));
    }

    @PostMapping
    public ResponseEntity<FraseDTO> create(@Valid @RequestBody FraseCreateDTO fraseCreateDTO) {
        return new ResponseEntity<>(fraseService.create(fraseCreateDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FraseDTO> update(@PathVariable Long id, @Valid @RequestBody FraseDTO fraseDTO) {
        return ResponseEntity.ok(fraseService.update(id, fraseDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fraseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/dia")
    public ResponseEntity<FraseDTO> getFraseDelDia(@RequestParam(required = false) LocalDate fecha) {
        return ResponseEntity.ok(fraseService.getFraseDelDia(fecha));
    }

    @PostMapping("/{id}/valoraciones")
    public ResponseEntity<FraseDTO> addValoracion(@PathVariable Long id, @RequestBody @Valid com.jordipatuel.frasescelebres.dto.ValoracionDTO valoracionDTO) {
        return ResponseEntity.ok(fraseService.addValoracion(id, valoracionDTO));
    }

    @GetMapping("/top")
    public ResponseEntity<java.util.List<FraseDTO>> getTopFrases(@RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(fraseService.getTopFrases(org.springframework.data.domain.PageRequest.of(0, limit)));
    }

    @GetMapping("/search")
    public ResponseEntity<java.util.List<FraseDTO>> searchFrases(@RequestParam String texto) {
        return ResponseEntity.ok(fraseService.searchFrases(texto));
    }

    @GetMapping("/liked")
    public ResponseEntity<java.util.List<FraseDTO>> getLikedFrases() {
        return ResponseEntity.ok(fraseService.getLikedFrases());
    }
}
