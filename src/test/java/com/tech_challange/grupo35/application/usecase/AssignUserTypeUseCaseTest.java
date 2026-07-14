package com.tech_challange.grupo35.application.usecase;

import com.tech_challange.grupo35.application.dto.AssignUserTypeRequest;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import com.tech_challange.grupo35.application.port.out.UserTypeRepository;
import com.tech_challange.grupo35.domain.exception.UserNotFoundException;
import com.tech_challange.grupo35.domain.exception.UserTypeNotFoundException;
import com.tech_challange.grupo35.domain.model.User;
import com.tech_challange.grupo35.domain.model.UserType;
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
class AssignUserTypeUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserTypeRepository userTypeRepository;

    @InjectMocks
    private AssignUserTypeUseCase useCase;

    @Test
    void assignsTypeWhenUserAndTypeExist() {
        UUID userId = UUID.randomUUID();
        UUID typeId = UUID.randomUUID();
        AssignUserTypeRequest request = new AssignUserTypeRequest(typeId);
        User user = mock(User.class);
        UserType userType = mock(UserType.class);
        User saved = mock(User.class);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userTypeRepository.findById(typeId)).thenReturn(Optional.of(userType));
        when(userRepository.save(user)).thenReturn(saved);

        User response = useCase.execute(userId, request);

        assertSame(saved, response);
        verify(user).assignType(userType);
    }

    @Test
    void throwsWhenUserNotFound() {
        UUID userId = UUID.randomUUID();
        AssignUserTypeRequest request = new AssignUserTypeRequest(UUID.randomUUID());
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> useCase.execute(userId, request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void throwsWhenUserTypeNotFound() {
        UUID userId = UUID.randomUUID();
        UUID typeId = UUID.randomUUID();
        AssignUserTypeRequest request = new AssignUserTypeRequest(typeId);
        User user = mock(User.class);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userTypeRepository.findById(typeId)).thenReturn(Optional.empty());

        assertThrows(UserTypeNotFoundException.class, () -> useCase.execute(userId, request));
        verify(userRepository, never()).save(any());
    }
}
