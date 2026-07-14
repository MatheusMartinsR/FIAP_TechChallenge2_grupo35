package com.tech_challange.grupo35.infrastructure.persistence.repository;

import com.tech_challange.grupo35.domain.model.UserType;
import com.tech_challange.grupo35.infrastructure.persistence.entity.UserTypeEntity;
import com.tech_challange.grupo35.infrastructure.persistence.jpa.UserTypeJpaRepository;
import com.tech_challange.grupo35.infrastructure.persistence.mapper.UserTypeEntityMapper;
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
class UserTypeRepositoryImplTest {

    @Mock
    private UserTypeJpaRepository jpaRepository;

    @Mock
    private UserTypeEntityMapper mapper;

    @InjectMocks
    private UserTypeRepositoryImpl repository;

    @Test
    void savesMappingBothWays() {
        UserType userType = mock(UserType.class);
        UserTypeEntity entity = mock(UserTypeEntity.class);
        UserTypeEntity savedEntity = mock(UserTypeEntity.class);
        UserType savedUserType = mock(UserType.class);
        when(mapper.toEntity(userType)).thenReturn(entity);
        when(jpaRepository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(savedUserType);

        assertSame(savedUserType, repository.save(userType));
    }

    @Test
    void findsByIdMappingToDomain() {
        UUID id = UUID.randomUUID();
        UserTypeEntity entity = mock(UserTypeEntity.class);
        UserType userType = mock(UserType.class);
        when(jpaRepository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(userType);

        assertSame(userType, repository.findById(id).orElseThrow());
    }

    @Test
    void findsByNameMappingToDomain() {
        UserTypeEntity entity = mock(UserTypeEntity.class);
        UserType userType = mock(UserType.class);
        when(jpaRepository.findByName("CUSTOMER")).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(userType);

        assertSame(userType, repository.findByName("CUSTOMER").orElseThrow());
    }

    @Test
    void findsAllMappingToDomain() {
        UserTypeEntity entity = mock(UserTypeEntity.class);
        UserType userType = mock(UserType.class);
        when(jpaRepository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(userType);

        List<UserType> result = repository.findAll();

        assertEquals(1, result.size());
        assertSame(userType, result.get(0));
    }

    @Test
    void delegatesExistenceChecks() {
        UUID id = UUID.randomUUID();
        when(jpaRepository.existsById(id)).thenReturn(true);
        when(jpaRepository.existsByName("CUSTOMER")).thenReturn(true);

        assertTrue(repository.existsById(id));
        assertTrue(repository.existsByName("CUSTOMER"));
    }

    @Test
    void delegatesDelete() {
        UUID id = UUID.randomUUID();
        repository.deleteById(id);
        verify(jpaRepository).deleteById(id);
    }
}
