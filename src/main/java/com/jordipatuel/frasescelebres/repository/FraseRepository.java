package com.jordipatuel.frasescelebres.repository;

import com.jordipatuel.frasescelebres.model.Frase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface FraseRepository extends JpaRepository<Frase, Long> {
    Optional<Frase> findByFechaProgramada(LocalDate fecha);
    Page<Frase> findByCategoriaId(Long categoriaId, Pageable pageable);
    boolean existsByFechaProgramada(LocalDate fecha);
    
    // Search by text
    List<Frase> findByTextoContainingIgnoreCase(String texto);

    // Top phrases by likes
    @Query("SELECT f FROM Frase f LEFT JOIN Valoracion v ON f.id = v.frase.id AND v.esLike = true GROUP BY f.id ORDER BY COUNT(v.id) DESC")
    List<Frase> findTopFrases(Pageable pageable);

    @Query("SELECT f FROM Frase f JOIN Valoracion v ON f.id = v.frase.id WHERE v.usuario.id = :usuarioId AND v.esLike = true")
    List<Frase> findLikedFrasesByUsuario(Long usuarioId);
}
