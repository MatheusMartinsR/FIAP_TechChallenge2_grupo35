package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.application.mapper.AddressMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class PresenterConfigTest {

    private final PresenterConfig config = new PresenterConfig();
    private final AddressMapper addressMapper = mock(AddressMapper.class);

    @Test
    void createsAllPresenterBeans() {
        assertNotNull(config.userTypePresenter());
        assertNotNull(config.userPresenter(addressMapper));
        assertNotNull(config.restaurantPresenter(addressMapper));
        assertNotNull(config.menuItemPresenter());
    }
}
