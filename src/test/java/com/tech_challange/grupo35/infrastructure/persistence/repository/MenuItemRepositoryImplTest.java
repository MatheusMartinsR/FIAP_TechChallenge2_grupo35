package com.tech_challange.grupo35.infrastructure.persistence.repository;

import com.tech_challange.grupo35.domain.model.MenuItem;
import com.tech_challange.grupo35.infrastructure.persistence.entity.MenuItemEntity;
import com.tech_challange.grupo35.infrastructure.persistence.jpa.MenuItemJpaRepository;
import com.tech_challange.grupo35.infrastructure.persistence.mapper.MenuItemEntityMapper;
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
class MenuItemRepositoryImplTest {

    @Mock
    private MenuItemJpaRepository jpaRepository;

    @Mock
    private MenuItemEntityMapper mapper;

    @InjectMocks
    private MenuItemRepositoryImpl repository;

    @Test
    void savesMappingBothWays() {
        MenuItem menuItem = mock(MenuItem.class);
        MenuItemEntity entity = mock(MenuItemEntity.class);
        MenuItemEntity savedEntity = mock(MenuItemEntity.class);
        MenuItem saved = mock(MenuItem.class);
        when(mapper.toEntity(menuItem)).thenReturn(entity);
        when(jpaRepository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(saved);

        assertSame(saved, repository.save(menuItem));
    }

    @Test
    void findsByRestaurantIdMappingToDomain() {
        UUID restaurantId = UUID.randomUUID();
        MenuItemEntity entity = mock(MenuItemEntity.class);
        MenuItem menuItem = mock(MenuItem.class);
        when(jpaRepository.findByRestaurantId(restaurantId)).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(menuItem);

        List<MenuItem> result = repository.findByRestaurantId(restaurantId);

        assertEquals(1, result.size());
        assertSame(menuItem, result.get(0));
    }

    @Test
    void findsByIdAndRestaurantIdMappingToDomain() {
        UUID id = UUID.randomUUID();
        UUID restaurantId = UUID.randomUUID();
        MenuItemEntity entity = mock(MenuItemEntity.class);
        MenuItem menuItem = mock(MenuItem.class);
        when(jpaRepository.findByIdAndRestaurantId(id, restaurantId)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(menuItem);

        assertSame(menuItem, repository.findByIdAndRestaurantId(id, restaurantId).orElseThrow());
    }

    @Test
    void delegatesExistsByIdAndRestaurantId() {
        UUID id = UUID.randomUUID();
        UUID restaurantId = UUID.randomUUID();
        when(jpaRepository.existsByIdAndRestaurantId(id, restaurantId)).thenReturn(true);
        assertTrue(repository.existsByIdAndRestaurantId(id, restaurantId));
    }

    @Test
    void delegatesDelete() {
        UUID id = UUID.randomUUID();
        repository.deleteById(id);
        verify(jpaRepository).deleteById(id);
    }
}
