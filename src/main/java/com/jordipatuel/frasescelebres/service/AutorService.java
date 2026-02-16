package com.jordipatuel.frasescelebres.service;

import com.jordipatuel.frasescelebres.dto.AutorCreateDTO;
import com.jordipatuel.frasescelebres.dto.AutorDTO;
import com.jordipatuel.frasescelebres.model.Autor;
import com.jordipatuel.frasescelebres.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;

    @Transactional(readOnly = true)
    public Page<AutorDTO> getAll(Pageable pageable) {
        return autorRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public AutorDTO getById(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado con id: " + id));
        return mapToDTO(autor);
    }

    @Transactional
    public AutorDTO create(AutorCreateDTO autorCreateDTO) {
        if (autorRepository.existsByNombre(autorCreateDTO.getNombre())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un autor con el nombre: " + autorCreateDTO.getNombre());
        }
        Autor autor = new Autor();
        autor.setNombre(autorCreateDTO.getNombre());
        autor.setNacimiento(autorCreateDTO.getNacimiento());
        autor.setFallecimiento(autorCreateDTO.getFallecimiento());
        autor.setProfesion(autorCreateDTO.getProfesion());

        Autor savedAutor = autorRepository.save(autor);
        return mapToDTO(savedAutor);
    }

    @Transactional
    public AutorDTO update(Long id, AutorDTO autorDTO) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado con id: " + id));

        // Check if name is being changed and if new name already exists
        if (!autor.getNombre().equalsIgnoreCase(autorDTO.getNombre()) && 
            autorRepository.existsByNombre(autorDTO.getNombre())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un autor con el nombre: " + autorDTO.getNombre());
        }

        autor.setNombre(autorDTO.getNombre());
        autor.setNacimiento(autorDTO.getNacimiento());
        autor.setFallecimiento(autorDTO.getFallecimiento());
        autor.setProfesion(autorDTO.getProfesion());

        Autor updatedAutor = autorRepository.save(autor);
        return mapToDTO(updatedAutor);
    }

    @Transactional
    public void delete(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado con id: " + id);
        }
        autorRepository.deleteById(id);
    }

    private AutorDTO mapToDTO(Autor autor) {
        return new AutorDTO(
                autor.getId(),
                autor.getNombre(),
                autor.getNacimiento(),
                autor.getFallecimiento(),
                autor.getProfesion()
        );
    }
}
