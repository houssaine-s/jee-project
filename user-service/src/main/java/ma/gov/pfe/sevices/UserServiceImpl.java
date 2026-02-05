package ma.gov.pfe.sevices;

import ma.gov.pfe.dtos.UserDto;
import ma.gov.pfe.mappers.UserMapper;
import ma.gov.pfe.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDto addUser(UserDto userDto) {
        return userMapper.userEntityToUserDto(userRepository.save(userMapper.userDtoToUserEntity(userDto)));
    }

    @Override
    public UserDto updateUser(UserDto userDto) {

        return userMapper.userEntityToUserDto(userRepository.save(userMapper.userDtoToUserEntity(userDto)));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);

    }

    @Override
    public List<UserDto> selectUsers() {

        return userRepository.findAll().stream().map(userMapper::userEntityToUserDto).collect(Collectors.toList());
    }

    @Override
    public UserDto getUser(Long id) {
        return userMapper.userEntityToUserDto(userRepository.findById(id).orElse(null));
    }

}
