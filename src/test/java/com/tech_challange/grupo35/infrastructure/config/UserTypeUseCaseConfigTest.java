package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.application.port.out.UserTypeRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class UserTypeUseCaseConfigTest {

    private final UserTypeUseCaseConfig config = new UserTypeUseCaseConfig();
    private final UserTypeRepository userTypeRepository = mock(UserTypeRepository.class);
    private final UserRepository userRepository = mock(UserRepository.class);

    @Test
    void createsAllUserTypeBeans() {
        assertNotNull(config.createUserType(userTypeRepository));
        assertNotNull(config.updateUserType(userTypeRepository));
        assertNotNull(config.getUserTypeById(userTypeRepository));
        assertNotNull(config.getUserTypeByName(userTypeRepository));
        assertNotNull(config.getAllUserTypes(userTypeRepository));
        assertNotNull(config.deleteUserType(userTypeRepository, userRepository));
    }
}
