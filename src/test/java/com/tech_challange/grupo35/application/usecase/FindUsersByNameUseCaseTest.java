package com.tech_challange.grupo35.application.usecase;

import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindUsersByNameUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private FindUsersByNameUseCase useCase;

    @Test
    void returnsUsersFromRepository() {
        List<User> expected = List.of(mock(User.class), mock(User.class));
        when(userRepository.findByNameContainingIgnoreCase("jo")).thenReturn(expected);

        List<User> result = useCase.execute("jo");

        assertSame(expected, result);
    }
}
