package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.application.mapper.AddressMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class MapperConfigTest {

    private final MapperConfig config = new MapperConfig();

    @Test
    void createsAllMapperBeans() {
        AddressMapper addressMapper = config.addressMapper();
        assertNotNull(addressMapper);
        assertNotNull(config.userMapper(addressMapper));
        assertNotNull(config.restaurantMapper(addressMapper));
        assertNotNull(config.menuItemMapper());
    }
}
