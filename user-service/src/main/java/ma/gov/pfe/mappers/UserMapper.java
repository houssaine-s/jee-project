package ma.gov.pfe.mappers;

import ma.gov.pfe.dtos.UserDto;
import ma.gov.pfe.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserEntity userDtoToUserEntity(UserDto userDto);
    UserDto userEntityToUserDto(UserEntity userEntity);
    List<UserDto> userEntityToUserDtoList(List<UserEntity> userEntityList);
}
