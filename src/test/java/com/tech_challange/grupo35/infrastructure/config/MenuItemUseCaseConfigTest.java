package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.application.mapper.MenuItemMapper;
import com.tech_challange.grupo35.application.port.out.MenuItemRepository;
import com.tech_challange.grupo35.application.port.out.RestaurantRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class MenuItemUseCaseConfigTest {

    private final MenuItemUseCaseConfig config = new MenuItemUseCaseConfig();
    private final RestaurantRepository restaurantRepository = mock(RestaurantRepository.class);
    private final MenuItemRepository menuItemRepository = mock(MenuItemRepository.class);
    private final MenuItemMapper menuItemMapper = mock(MenuItemMapper.class);

    @Test
    void createsAllMenuItemBeans() {
        assertNotNull(config.createMenuItem(restaurantRepository, menuItemRepository, menuItemMapper));
        assertNotNull(config.updateMenuItem(restaurantRepository, menuItemRepository, menuItemMapper));
        assertNotNull(config.getMenuItemById(restaurantRepository, menuItemRepository));
        assertNotNull(config.getMenuItemsByRestaurant(restaurantRepository, menuItemRepository));
        assertNotNull(config.deleteMenuItem(restaurantRepository, menuItemRepository));
    }
}
