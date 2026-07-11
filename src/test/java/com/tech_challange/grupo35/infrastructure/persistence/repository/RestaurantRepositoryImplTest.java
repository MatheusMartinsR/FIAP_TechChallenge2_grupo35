package com.tech_challange.grupo35.infrastructure.persistence.repository;

import com.tech_challange.grupo35.domain.model.Restaurant;
import com.tech_challange.grupo35.infrastructure.persistence.entity.RestaurantEntity;
import com.tech_challange.grupo35.infrastructure.persistence.jpa.RestaurantJpaRepository;
import com.tech_challange.grupo35.infrastructure.persistence.mapper.RestaurantEntityMapper;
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
class RestaurantRepositoryImplTest {

    @Mock
    private RestaurantJpaRepository jpaRepository;

    @Mock
    private RestaurantEntityMapper mapper;

    @InjectMocks
    private RestaurantRepositoryImpl repository;

    @Test
    void savesMappingBothWays() {
        Restaurant restaurant = mock(Restaurant.class);
        RestaurantEntity entity = mock(RestaurantEntity.class);
        RestaurantEntity savedEntity = mock(RestaurantEntity.class);
        Restaurant saved = mock(Restaurant.class);
        when(mapper.toEntity(restaurant)).thenReturn(entity);
        when(jpaRepository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(saved);

        assertSame(saved, repository.save(restaurant));
    }

    @Test
    void findsByIdMappingToDomain() {
        UUID id = UUID.randomUUID();
        RestaurantEntity entity = mock(RestaurantEntity.class);
        Restaurant restaurant = mock(Restaurant.class);
        when(jpaRepository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(restaurant);

        assertSame(restaurant, repository.findById(id).orElseThrow());
    }

    @Test
    void findsAllMappingToDomain() {
        RestaurantEntity entity = mock(RestaurantEntity.class);
        Restaurant restaurant = mock(Restaurant.class);
        when(jpaRepository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(restaurant);

        List<Restaurant> result = repository.findAll();

        assertEquals(1, result.size());
        assertSame(restaurant, result.get(0));
    }

    @Test
    void delegatesExistsById() {
        UUID id = UUID.randomUUID();
        when(jpaRepository.existsById(id)).thenReturn(true);
        assertTrue(repository.existsById(id));
    }

    @Test
    void delegatesDelete() {
        UUID id = UUID.randomUUID();
        repository.deleteById(id);
        verify(jpaRepository).deleteById(id);
    }
}
