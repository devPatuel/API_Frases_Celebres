package com.jordipatuel.frasescelebres.repository;

import com.jordipatuel.frasescelebres.model.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {
    Optional<Valoracion> findByFraseIdAndUsuarioId(Long fraseId, Long usuarioId);
    long countByFraseIdAndEsLikeTrue(Long fraseId);
}
