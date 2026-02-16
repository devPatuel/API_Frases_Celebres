package com.jordipatuel.frasescelebres.controller.rest;

import com.jordipatuel.frasescelebres.config.Config;
import com.jordipatuel.frasescelebres.dto.AutorCreateDTO;
import com.jordipatuel.frasescelebres.dto.AutorDTO;
import com.jordipatuel.frasescelebres.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Config.API_URL + "/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public ResponseEntity<Page<AutorDTO>> getAll(Pageable pageable) {
        return ResponseEntity.ok(autorService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.getById(id));
    }

    @PostMapping
    public ResponseEntity<AutorDTO> create(@Valid @RequestBody AutorCreateDTO autorCreateDTO) {
        return new ResponseEntity<>(autorService.create(autorCreateDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorDTO> update(@PathVariable Long id, @Valid @RequestBody AutorDTO autorDTO) {
        return ResponseEntity.ok(autorService.update(id, autorDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        autorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
