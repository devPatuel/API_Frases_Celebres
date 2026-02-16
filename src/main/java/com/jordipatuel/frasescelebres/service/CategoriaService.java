package com.jordipatuel.frasescelebres.service;

import com.jordipatuel.frasescelebres.dto.CategoriaCreateDTO;
import com.jordipatuel.frasescelebres.dto.CategoriaDTO;
import com.jordipatuel.frasescelebres.dto.FraseDTO;
import com.jordipatuel.frasescelebres.model.Categoria;
import com.jordipatuel.frasescelebres.model.Frase;
import com.jordipatuel.frasescelebres.model.Valoracion;
import com.jordipatuel.frasescelebres.repository.CategoriaRepository;
import com.jordipatuel.frasescelebres.repository.FraseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final FraseRepository fraseRepository;

    @Transactional(readOnly = true)
    public Page<CategoriaDTO> getAll(Pageable pageable) {
        return categoriaRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public CategoriaDTO getById(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + id));
        return mapToDTO(categoria);
    }

    @Transactional(readOnly = true)
    public Page<FraseDTO> getFrasesByCategoria(Long id, Pageable pageable) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + id);
        }
        return fraseRepository.findByCategoriaId(id, pageable)
                .map(this::mapToFraseDTO);
    }

    @Transactional
    public CategoriaDTO create(CategoriaCreateDTO createDTO) {
        if (categoriaRepository.existsByNombre(createDTO.getNombre())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una categoría con el nombre: " + createDTO.getNombre());
        }
        Categoria categoria = new Categoria();
        categoria.setNombre(createDTO.getNombre());
        return mapToDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public CategoriaDTO update(Long id, CategoriaDTO categoriaDTO) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + id));

        if (!categoria.getNombre().equalsIgnoreCase(categoriaDTO.getNombre()) &&
                categoriaRepository.existsByNombre(categoriaDTO.getNombre())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una categoría con el nombre: " + categoriaDTO.getNombre());
        }

        categoria.setNombre(categoriaDTO.getNombre());
        return mapToDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public void delete(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + id);
        }
        categoriaRepository.deleteById(id);
    }

    private CategoriaDTO mapToDTO(Categoria categoria) {
        return new CategoriaDTO(categoria.getId(), categoria.getNombre());
    }

    private FraseDTO mapToFraseDTO(Frase frase) {
        long likes = frase.getValoraciones().stream()
                .filter(Valoracion::isEsLike)
                .count();

        return new FraseDTO(
                frase.getId(), frase.getTexto(), frase.getFechaProgramada(),
                frase.getAutor().getId(), frase.getAutor().getNombre(),
                frase.getCategoria().getId(), frase.getCategoria().getNombre(),
                frase.getVisitas(),
                likes);
    }
}