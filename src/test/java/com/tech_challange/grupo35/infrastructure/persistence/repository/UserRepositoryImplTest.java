package com.tech_challange.grupo35.infrastructure.persistence.repository;

import com.tech_challange.grupo35.domain.model.User;
import com.tech_challange.grupo35.infrastructure.persistence.entity.UserEntity;
import com.tech_challange.grupo35.infrastructure.persistence.jpa.UserJpaRepository;
import com.tech_challange.grupo35.infrastructure.persistence.mapper.UserEntityMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserRepositoryImplTest {

    @Mock
    private UserJpaRepository jpaRepository;

    @Mock
    private UserEntityMapper mapper;

    @InjectMocks
    private UserRepositoryImpl repository;

    @Test
    void savesMappingBothWays() {
        User user = mock(User.class);
        UserEntity entity = mock(UserEntity.class);
        UserEntity savedEntity = mock(UserEntity.class);
        User savedUser = mock(User.class);
        when(mapper.toEntity(user)).thenReturn(entity);
        when(jpaRepository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(savedUser);

        assertSame(savedUser, repository.save(user));
    }

    @Test
    void findsByIdMappingToDomain() {
        UUID id = UUID.randomUUID();
        UserEntity entity = mock(UserEntity.class);
        User user = mock(User.class);
        when(jpaRepository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(user);

        Optional<User> result = repository.findById(id);

        assertTrue(result.isPresent());
        assertSame(user, result.get());
    }

    @Test
    void findsByLoginMappingToDomain() {
        UserEntity entity = mock(UserEntity.class);
        User user = mock(User.class);
        when(jpaRepository.findByLogin("joao")).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(user);

        assertSame(user, repository.findByLogin("joao").orElseThrow());
    }

    @Test
    void findsByNameContainingMappingToDomain() {
        UserEntity entity = mock(UserEntity.class);
        User user = mock(User.class);
        when(jpaRepository.findByNameContainingIgnoreCase("jo")).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(user);

        List<User> result = repository.findByNameContainingIgnoreCase("jo");

        assertEquals(1, result.size());
        assertSame(user, result.get(0));
    }

    @Test
    void delegatesExistenceChecks() {
        UUID id = UUID.randomUUID();
        when(jpaRepository.existsByEmail("a@b.com")).thenReturn(true);
        when(jpaRepository.existsByLogin("joao")).thenReturn(true);
        when(jpaRepository.existsByCpf("123")).thenReturn(true);
        when(jpaRepository.existsById(id)).thenReturn(true);
        when(jpaRepository.existsByUserTypeId(id)).thenReturn(true);

        assertTrue(repository.existsByEmail("a@b.com"));
        assertTrue(repository.existsByLogin("joao"));
        assertTrue(repository.existsByCpf("123"));
        assertTrue(repository.existsById(id));
        assertTrue(repository.existsByUserTypeId(id));
    }

    @Test
    void delegatesDelete() {
        UUID id = UUID.randomUUID();
        repository.deleteById(id);
        verify(jpaRepository).deleteById(id);
    }
}
