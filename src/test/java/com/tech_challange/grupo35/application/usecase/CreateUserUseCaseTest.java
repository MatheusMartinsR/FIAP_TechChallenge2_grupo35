package com.tech_challange.grupo35.application.usecase;

import com.tech_challange.grupo35.application.dto.AddressDto;
import com.tech_challange.grupo35.application.dto.CreateUserRequest;
import com.tech_challange.grupo35.application.mapper.UserMapper;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.domain.exception.CpfAlreadyExistsException;
import com.tech_challange.grupo35.domain.exception.EmailAlreadyExistsException;
import com.tech_challange.grupo35.domain.exception.LoginAlreadyExistsException;
import com.tech_challange.grupo35.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private CreateUserUseCase useCase;

    private CreateUserRequest request() {
        AddressDto address = new AddressDto("Rua A", "1", "Centro", "Cidade", "ST", "00000-000");
        return new CreateUserRequest("João", "joao@email.com", "joao", "senha123", address, "12345678900");
    }

    @Test
    void createsUserWhenDataIsFree() {
        CreateUserRequest request = request();
        User model = mock(User.class);
        User saved = mock(User.class);

        when(userRepository.existsByEmail(request.email())).thenReturn(false);
        when(userRepository.existsByLogin(request.login())).thenReturn(false);
        when(userRepository.existsByCpf(request.cpf())).thenReturn(false);
        when(userMapper.toModel(request)).thenReturn(model);
        when(userRepository.save(model)).thenReturn(saved);

        User response = useCase.execute(request);

        assertSame(saved, response);
        verify(userRepository).save(model);
    }

    @Test
    void throwsWhenEmailAlreadyExists() {
        CreateUserRequest request = request();
        when(userRepository.existsByEmail(request.email())).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class, () -> useCase.execute(request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void throwsWhenLoginAlreadyExists() {
        CreateUserRequest request = request();
        when(userRepository.existsByEmail(request.email())).thenReturn(false);
        when(userRepository.existsByLogin(request.login())).thenReturn(true);

        assertThrows(LoginAlreadyExistsException.class, () -> useCase.execute(request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void throwsWhenCpfAlreadyExists() {
        CreateUserRequest request = request();
        when(userRepository.existsByEmail(request.email())).thenReturn(false);
        when(userRepository.existsByLogin(request.login())).thenReturn(false);
        when(userRepository.existsByCpf(request.cpf())).thenReturn(true);

        assertThrows(CpfAlreadyExistsException.class, () -> useCase.execute(request));
        verify(userRepository, never()).save(any());
    }
}
