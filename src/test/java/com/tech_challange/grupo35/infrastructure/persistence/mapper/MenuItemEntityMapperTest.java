package com.tech_challange.grupo35.infrastructure.persistence.mapper;

import com.tech_challange.grupo35.domain.model.MenuItem;
import com.tech_challange.grupo35.domain.model.Restaurant;
import com.tech_challange.grupo35.infrastructure.persistence.entity.MenuItemEntity;
import com.tech_challange.grupo35.infrastructure.persistence.entity.RestaurantEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MenuItemEntityMapperTest {

    @Mock
    private RestaurantEntityMapper restaurantMapper;

    @InjectMocks
    private MenuItemEntityMapper mapper;

    @Test
    void toDomainMapsAllFields() {
        RestaurantEntity restaurantEntity = mock(RestaurantEntity.class);
        Restaurant restaurant = mock(Restaurant.class);
        when(restaurantMapper.toDomain(restaurantEntity)).thenReturn(restaurant);

        MenuItemEntity entity = new MenuItemEntity();
        entity.setId(UUID.randomUUID());
        entity.setName("Lasanha");
        entity.setDescription("Massa");
        entity.setPrice(new BigDecimal("49.90"));
        entity.setAvailableOnlyInRestaurant(true);
        entity.setPhotoPath("/img.jpg");
        entity.setRestaurant(restaurantEntity);

        MenuItem item = mapper.toDomain(entity);

        assertEquals("Lasanha", item.getName());
        assertEquals(new BigDecimal("49.90"), item.getPrice());
        assertSame(restaurant, item.getRestaurant());
    }

    @Test
    void toEntityMapsAllFields() {
        Restaurant restaurant = mock(Restaurant.class);
        RestaurantEntity restaurantEntity = mock(RestaurantEntity.class);
        when(restaurantMapper.toEntity(restaurant)).thenReturn(restaurantEntity);

        MenuItem item = MenuItem.reconstitute(UUID.randomUUID(), "Lasanha", "Massa",
                new BigDecimal("49.90"), true, "/img.jpg", restaurant);

        MenuItemEntity entity = mapper.toEntity(item);

        assertEquals("Lasanha", entity.getName());
        assertEquals(new BigDecimal("49.90"), entity.getPrice());
        assertSame(restaurantEntity, entity.getRestaurant());
    }

    @Test
    void returnsNullForNullInput() {
        assertNull(mapper.toDomain(null));
        assertNull(mapper.toEntity(null));
    }
}
