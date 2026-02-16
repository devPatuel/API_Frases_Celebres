package com.jordipatuel.frasescelebres.controller.rest;

import com.jordipatuel.frasescelebres.config.Config;
import com.jordipatuel.frasescelebres.dto.CategoriaCreateDTO;
import com.jordipatuel.frasescelebres.dto.CategoriaDTO;
import com.jordipatuel.frasescelebres.dto.FraseDTO;
import com.jordipatuel.frasescelebres.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Config.API_URL + "/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<Page<CategoriaDTO>> getAll(Pageable pageable) {
        return ResponseEntity.ok(categoriaService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.getById(id));
    }

    @GetMapping("/{id}/frases")
    public ResponseEntity<Page<FraseDTO>> getFrasesByCategoria(@PathVariable Long id, Pageable pageable) {
        return ResponseEntity.ok(categoriaService.getFrasesByCategoria(id, pageable));
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> create(@Valid @RequestBody CategoriaCreateDTO categoriaCreateDTO) {
        return new ResponseEntity<>(categoriaService.create(categoriaCreateDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> update(@PathVariable Long id, @Valid @RequestBody CategoriaDTO categoriaDTO) {
        return ResponseEntity.ok(categoriaService.update(id, categoriaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoriaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
