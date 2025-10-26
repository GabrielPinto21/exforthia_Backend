package exforthia.backend.repository;

import exforthia.backend.entity.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    Optional<Perfil> findByReferenciaPerfil(String referenciaPerfil);

    boolean existsByReferenciaPerfil(String referenciaPerfil);

    Optional<Perfil> findByCorreo(String correo);
}
