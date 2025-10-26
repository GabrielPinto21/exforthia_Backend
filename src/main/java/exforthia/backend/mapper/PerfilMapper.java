package exforthia.backend.mapper;

import exforthia.backend.dto.PerfilDTO;
import exforthia.backend.entity.Perfil;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface PerfilMapper {

    PerfilDTO toDTO(Perfil perfil);

    Perfil toEntity(PerfilDTO perfilDTO);

    List<PerfilDTO> toDTOList(List<Perfil> perfiles);

    void updateEntityFromDTO(PerfilDTO perfilDTO, @MappingTarget Perfil perfil);
}
