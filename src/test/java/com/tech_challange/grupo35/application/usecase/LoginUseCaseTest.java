package com.tech_challange.grupo35.application.usecase;

import com.tech_challange.grupo35.application.dto.LoginResponse;
import com.tech_challange.grupo35.application.port.out.TokenService;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.domain.exception.InvalidPasswordException;
import com.tech_challange.grupo35.domain.exception.UserNotFoundException;
import com.tech_challange.grupo35.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoginUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private TokenService tokenService;

    @InjectMocks
    private LoginUseCase useCase;

    @Test
    void returnsTokenWhenCredentialsAreValid() {
        User user = mock(User.class);
        when(userRepository.findByLogin("joao")).thenReturn(Optional.of(user));
        when(user.passwordMatches("senha123")).thenReturn(true);
        when(tokenService.generateToken("joao")).thenReturn("token-123");

        LoginResponse response = useCase.execute("joao", "senha123");

        assertEquals("token-123", response.token());
    }

    @Test
    void throwsWhenUserNotFound() {
        when(userRepository.findByLogin("joao")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> useCase.execute("joao", "senha123"));
    }

    @Test
    void throwsWhenPasswordDoesNotMatch() {
        User user = mock(User.class);
        when(userRepository.findByLogin("joao")).thenReturn(Optional.of(user));
        when(user.passwordMatches("errada")).thenReturn(false);

        assertThrows(InvalidPasswordException.class, () -> useCase.execute("joao", "errada"));
    }
}
