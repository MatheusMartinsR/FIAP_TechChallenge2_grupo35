package com.tech_challange.grupo35.application.usecase;

import com.tech_challange.grupo35.application.dto.ChangePasswordRequest;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.domain.exception.UserNotFoundException;
import com.tech_challange.grupo35.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChangePasswordUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ChangePasswordUseCase useCase;

    @Test
    void changesPasswordWhenUserExists() {
        UUID id = UUID.randomUUID();
        ChangePasswordRequest request = new ChangePasswordRequest("atual", "nova");
        User user = mock(User.class);
        when(userRepository.findById(id)).thenReturn(Optional.of(user));

        useCase.execute(id, request);

        verify(user).changePassword("atual", "nova");
        verify(userRepository).save(user);
    }

    @Test
    void throwsWhenUserNotFound() {
        UUID id = UUID.randomUUID();
        ChangePasswordRequest request = new ChangePasswordRequest("atual", "nova");
        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> useCase.execute(id, request));
        verify(userRepository, never()).save(any());
    }
}
