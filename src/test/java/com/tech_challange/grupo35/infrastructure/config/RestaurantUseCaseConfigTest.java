package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.application.mapper.RestaurantMapper;
import com.tech_challange.grupo35.application.port.out.RestaurantRepository;
import com.tech_challange.grupo35.application.port.out.UserRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class RestaurantUseCaseConfigTest {

    private final RestaurantUseCaseConfig config = new RestaurantUseCaseConfig();
    private final RestaurantRepository restaurantRepository = mock(RestaurantRepository.class);
    private final UserRepository userRepository = mock(UserRepository.class);
    private final RestaurantMapper restaurantMapper = mock(RestaurantMapper.class);

    @Test
    void createsAllRestaurantBeans() {
        assertNotNull(config.createRestaurant(restaurantRepository, userRepository, restaurantMapper));
        assertNotNull(config.updateRestaurant(restaurantRepository, userRepository, restaurantMapper));
        assertNotNull(config.getRestaurantById(restaurantRepository));
        assertNotNull(config.getAllRestaurants(restaurantRepository));
        assertNotNull(config.deleteRestaurant(restaurantRepository));
    }
}
