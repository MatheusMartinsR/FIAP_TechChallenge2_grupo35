package com.tech_challange.grupo35.application.usecase;

import com.tech_challange.grupo35.application.dto.UpdateUserRequest;
import com.tech_challange.grupo35.application.mapper.UserMapper;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.domain.exception.CpfAlreadyExistsException;
import com.tech_challange.grupo35.domain.exception.EmailAlreadyExistsException;
import com.tech_challange.grupo35.domain.exception.LoginAlreadyExistsException;
import com.tech_challange.grupo35.domain.exception.UserNotFoundException;
import com.tech_challange.grupo35.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UpdateUserUseCase useCase;

    @Test
    void updatesWhenFoundAndNoConflicts() {
        UUID id = UUID.randomUUID();
        UpdateUserRequest request = new UpdateUserRequest("Novo Nome", null, null, null, null);
        User user = mock(User.class);
        User updated = mock(User.class);
        User saved = mock(User.class);

        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        when(userMapper.updateModel(user, request)).thenReturn(updated);
        when(userRepository.save(updated)).thenReturn(saved);

        User response = useCase.execute(id, request);

        assertSame(saved, response);
        verify(userRepository).save(updated);
    }

    @Test
    void throwsWhenUserNotFound() {
        UUID id = UUID.randomUUID();
        UpdateUserRequest request = new UpdateUserRequest("Novo Nome", null, null, null, null);
        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> useCase.execute(id, request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void throwsWhenEmailConflict() {
        UUID id = UUID.randomUUID();
        UpdateUserRequest request = new UpdateUserRequest(null, "novo@email.com", null, null, null);
        User user = mock(User.class);

        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        when(user.getEmail()).thenReturn("antigo@email.com");
        when(userRepository.existsByEmail("novo@email.com")).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class, () -> useCase.execute(id, request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void throwsWhenLoginConflict() {
        UUID id = UUID.randomUUID();
        UpdateUserRequest request = new UpdateUserRequest(null, null, "novoLogin", null, null);
        User user = mock(User.class);

        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        when(user.getLogin()).thenReturn("antigoLogin");
        when(userRepository.existsByLogin("novoLogin")).thenReturn(true);

        assertThrows(LoginAlreadyExistsException.class, () -> useCase.execute(id, request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void throwsWhenCpfConflict() {
        UUID id = UUID.randomUUID();
        UpdateUserRequest request = new UpdateUserRequest(null, null, null, null, "99999999999");
        User user = mock(User.class);

        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        when(user.getCpf()).thenReturn("11111111111");
        when(userRepository.existsByCpf("99999999999")).thenReturn(true);

        assertThrows(CpfAlreadyExistsException.class, () -> useCase.execute(id, request));
        verify(userRepository, never()).save(any());
    }
}
