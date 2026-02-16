package com.jordipatuel.frasescelebres.service;

import com.jordipatuel.frasescelebres.dto.FraseCreateDTO;
import com.jordipatuel.frasescelebres.dto.FraseDTO;
import com.jordipatuel.frasescelebres.model.Autor;
import com.jordipatuel.frasescelebres.model.Categoria;
import com.jordipatuel.frasescelebres.model.Frase;
import com.jordipatuel.frasescelebres.repository.AutorRepository;
import com.jordipatuel.frasescelebres.repository.CategoriaRepository;
import com.jordipatuel.frasescelebres.repository.FraseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import com.jordipatuel.frasescelebres.dto.ValoracionDTO;
import com.jordipatuel.frasescelebres.model.Valoracion;
import com.jordipatuel.frasescelebres.model.Usuario;
import com.jordipatuel.frasescelebres.repository.ValoracionRepository;
import com.jordipatuel.frasescelebres.repository.UsuarioRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

@Service
@RequiredArgsConstructor
public class FraseService {

    private final FraseRepository fraseRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;
    private final ValoracionRepository valoracionRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public Page<FraseDTO> getAll(Pageable pageable) {
        return fraseRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    @Transactional
    public FraseDTO getById(Long id) {
        Frase frase = fraseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada con id: " + id));
        frase.setVisitas(frase.getVisitas() + 1);
        fraseRepository.save(frase);
        return mapToDTO(frase);
    }

    @Transactional(readOnly = true)
    public FraseDTO getFraseDelDia(LocalDate fecha) {
        LocalDate targetDate = (fecha != null) ? fecha : LocalDate.now();
        Frase frase = fraseRepository.findByFechaProgramada(targetDate)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay frase programada para la fecha: " + targetDate));
        return mapToDTO(frase);
    }

    @Transactional
    public FraseDTO create(FraseCreateDTO createDTO) {
        Autor autor = autorRepository.findById(createDTO.getAutorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado con id: " + createDTO.getAutorId()));
        Categoria categoria = categoriaRepository.findById(createDTO.getCategoriaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + createDTO.getCategoriaId()));

        if (createDTO.getFechaProgramada() != null && fraseRepository.existsByFechaProgramada(createDTO.getFechaProgramada())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una frase programada para la fecha: " + createDTO.getFechaProgramada());
        }

        Frase frase = new Frase();
        frase.setTexto(createDTO.getTexto());
        frase.setFechaProgramada(createDTO.getFechaProgramada());
        frase.setAutor(autor);
        frase.setCategoria(categoria);

        return mapToDTO(fraseRepository.save(frase));
    }

    @Transactional
    public FraseDTO update(Long id, FraseDTO updateDTO) {
        Frase frase = fraseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada con id: " + id));

        if (updateDTO.getAutorId() != null && !frase.getAutor().getId().equals(updateDTO.getAutorId())) {
            Autor autor = autorRepository.findById(updateDTO.getAutorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado con id: " + updateDTO.getAutorId()));
            frase.setAutor(autor);
        }

        if (updateDTO.getCategoriaId() != null && !frase.getCategoria().getId().equals(updateDTO.getCategoriaId())) {
            Categoria categoria = categoriaRepository.findById(updateDTO.getCategoriaId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada con id: " + updateDTO.getCategoriaId()));
            frase.setCategoria(categoria);
        }

        if (updateDTO.getFechaProgramada() != null && !updateDTO.getFechaProgramada().equals(frase.getFechaProgramada())) {
            if (fraseRepository.existsByFechaProgramada(updateDTO.getFechaProgramada())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una frase programada para la fecha: " + updateDTO.getFechaProgramada());
            }
        }

        frase.setTexto(updateDTO.getTexto());
        frase.setFechaProgramada(updateDTO.getFechaProgramada());

        return mapToDTO(fraseRepository.save(frase));
    }

    @Transactional
    public void delete(Long id) {
        if (!fraseRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada con id: " + id);
        }
        fraseRepository.deleteById(id);
    }
    public FraseDTO addValoracion(Long fraseId, ValoracionDTO valoracionDTO) {
        Frase frase = fraseRepository.findById(fraseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada con id: " + fraseId));

        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username;
        if (principal instanceof UserDetails) {
            username = ((UserDetails) principal).getUsername();
        } else {
            username = principal.toString();
        }

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado: " + username));

        Valoracion valoracion = valoracionRepository.findByFraseIdAndUsuarioId(fraseId, usuario.getId())
                .orElse(new Valoracion());

        valoracion.setFrase(frase);
        valoracion.setUsuario(usuario);
        valoracion.setEsLike(valoracionDTO.isEsLike());

        valoracionRepository.save(valoracion);

        return mapToDTO(frase);
    }

    @Transactional(readOnly = true)
    public List<FraseDTO> getTopFrases(Pageable pageable) {
        return fraseRepository.findTopFrases(pageable).stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FraseDTO> searchFrases(String texto) {
        return fraseRepository.findByTextoContainingIgnoreCase(texto).stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FraseDTO> getLikedFrases() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username;
        if (principal instanceof UserDetails) {
            username = ((UserDetails) principal).getUsername();
        } else {
            username = principal.toString();
        }

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado: " + username));

        return fraseRepository.findLikedFrasesByUsuario(usuario.getId()).stream()
                .map(this::mapToDTO)
                .toList();
    }


    public FraseDTO mapToDTO(Frase frase) {
        return new FraseDTO(
                frase.getId(), frase.getTexto(), frase.getFechaProgramada(),
                frase.getAutor().getId(), frase.getAutor().getNombre(),
                frase.getCategoria().getId(), frase.getCategoria().getNombre(),
                frase.getVisitas(),
                valoracionRepository.countByFraseIdAndEsLikeTrue(frase.getId()));
    }
}