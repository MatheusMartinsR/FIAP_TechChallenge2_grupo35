package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.application.mapper.UserMapper;
import com.tech_challange.grupo35.application.port.out.TokenService;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.application.port.out.UserTypeRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class UserUseCaseConfigTest {

    private final UserUseCaseConfig config = new UserUseCaseConfig();
    private final UserRepository userRepository = mock(UserRepository.class);
    private final UserTypeRepository userTypeRepository = mock(UserTypeRepository.class);
    private final UserMapper userMapper = mock(UserMapper.class);
    private final TokenService tokenService = mock(TokenService.class);

    @Test
    void createsAllUserBeans() {
        assertNotNull(config.createUser(userRepository, userMapper));
        assertNotNull(config.updateUser(userRepository, userMapper));
        assertNotNull(config.deleteUser(userRepository));
        assertNotNull(config.findUsersByName(userRepository));
        assertNotNull(config.changePassword(userRepository));
        assertNotNull(config.loginUser(userRepository, tokenService));
        assertNotNull(config.assignUserType(userRepository, userTypeRepository));
    }
}
