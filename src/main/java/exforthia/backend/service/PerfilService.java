package exforthia.backend.service;

import exforthia.backend.dto.PerfilDTO;
import exforthia.backend.entity.Perfil;
import exforthia.backend.mapper.PerfilMapper;
import exforthia.backend.repository.PerfilRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PerfilService {

    private final PerfilRepository perfilRepository;
    private final PerfilMapper perfilMapper;

    /**
     * Crear un nuevo perfil
     */
    public PerfilDTO crearPerfil(PerfilDTO perfilDTO) {
        if (perfilRepository.existsByReferenciaPerfil(perfilDTO.getReferenciaPerfil())) {
            throw new IllegalArgumentException("Ya existe un perfil con la referencia: " + perfilDTO.getReferenciaPerfil());
        }

        Perfil perfil = perfilMapper.toEntity(perfilDTO);
        Perfil perfilGuardado = perfilRepository.save(perfil);
        return perfilMapper.toDTO(perfilGuardado);
    }

    /**
     * Obtener todos los perfiles
     */
    @Transactional(readOnly = true)
    public List<PerfilDTO> obtenerTodosLosPerfiles() {
        List<Perfil> perfiles = perfilRepository.findAll();
        return perfilMapper.toDTOList(perfiles);
    }

    /**
     * Obtener un perfil por ID
     */
    @Transactional(readOnly = true)
    public PerfilDTO obtenerPerfilPorId(Long id) {
        Perfil perfil = perfilRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Perfil no encontrado con ID: " + id));
        return perfilMapper.toDTO(perfil);
    }

    /**
     * Obtener un perfil por referencia
     */
    @Transactional(readOnly = true)
    public PerfilDTO obtenerPerfilPorReferencia(String referencia) {
        Perfil perfil = perfilRepository.findByReferenciaPerfil(referencia)
                .orElseThrow(() -> new IllegalArgumentException("Perfil no encontrado con referencia: " + referencia));
        return perfilMapper.toDTO(perfil);
    }

    /**
     * Actualizar un perfil existente
     */
    public PerfilDTO actualizarPerfil(Long id, PerfilDTO perfilDTO) {
        Perfil perfilExistente = perfilRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Perfil no encontrado con ID: " + id));

        // Verificar si se intenta cambiar la referencia y si ya existe
        if (!perfilExistente.getReferenciaPerfil().equals(perfilDTO.getReferenciaPerfil()) &&
                perfilRepository.existsByReferenciaPerfil(perfilDTO.getReferenciaPerfil())) {
            throw new IllegalArgumentException("Ya existe un perfil con la referencia: " + perfilDTO.getReferenciaPerfil());
        }

        perfilMapper.updateEntityFromDTO(perfilDTO, perfilExistente);
        Perfil perfilActualizado = perfilRepository.save(perfilExistente);
        return perfilMapper.toDTO(perfilActualizado);
    }

    /**
     * Eliminar un perfil por ID
     */
    public void eliminarPerfil(Long id) {
        if (!perfilRepository.existsById(id)) {
            throw new IllegalArgumentException("Perfil no encontrado con ID: " + id);
        }
        perfilRepository.deleteById(id);
    }
}
