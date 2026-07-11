package com.tech_challange.grupo35.application.mapper;

import com.tech_challange.grupo35.application.dto.CreateMenuItemRequest;
import com.tech_challange.grupo35.application.dto.UpdateMenuItemRequest;
import com.tech_challange.grupo35.domain.model.MenuItem;
import com.tech_challange.grupo35.domain.model.Restaurant;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class MenuItemMapperTest {

    private final MenuItemMapper mapper = new MenuItemMapper();

    private Restaurant restaurant() {
        return Restaurant.reconstitute(UUID.randomUUID(), "Resto", null, "Italiana", "09-18", null);
    }

    @Test
    void toModelMapsAllFields() {
        Restaurant restaurant = restaurant();
        CreateMenuItemRequest request =
                new CreateMenuItemRequest("Lasanha", "Massa", new BigDecimal("49.90"), true, "/img.jpg");

        MenuItem item = mapper.toModel(request, restaurant);

        assertEquals("Lasanha", item.getName());
        assertEquals("Massa", item.getDescription());
        assertEquals(new BigDecimal("49.90"), item.getPrice());
        assertEquals(true, item.getAvailableOnlyInRestaurant());
        assertEquals("/img.jpg", item.getPhotoPath());
        assertSame(restaurant, item.getRestaurant());
    }

    @Test
    void updateModelMutatesExistingItem() {
        Restaurant restaurant = restaurant();
        MenuItem current = MenuItem.reconstitute(UUID.randomUUID(), "Antigo", "Desc antiga",
                new BigDecimal("10.00"), false, "/old.jpg", restaurant);
        UpdateMenuItemRequest request =
                new UpdateMenuItemRequest("Novo", "Desc nova", new BigDecimal("20.00"), true, "/new.jpg");

        MenuItem result = mapper.updateModel(current, request);

        assertSame(current, result);
        assertEquals("Novo", current.getName());
        assertEquals(new BigDecimal("20.00"), current.getPrice());
        assertEquals(true, current.getAvailableOnlyInRestaurant());
    }
}
