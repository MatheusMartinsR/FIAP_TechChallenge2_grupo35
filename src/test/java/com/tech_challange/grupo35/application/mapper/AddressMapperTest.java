package com.tech_challange.grupo35.application.mapper;

import com.tech_challange.grupo35.application.dto.AddressDto;
import com.tech_challange.grupo35.domain.model.Address;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AddressMapperTest {

    private final AddressMapper mapper = new AddressMapper();

    @Test
    void toDomainMapsAllFields() {
        AddressDto dto = new AddressDto("Rua A", "10", "Centro", "Cidade", "ST", "00000-000");

        Address address = mapper.toDomain(dto);

        assertEquals("Rua A", address.getStreet());
        assertEquals("10", address.getNumber());
        assertEquals("Centro", address.getNeighborhood());
        assertEquals("Cidade", address.getCity());
        assertEquals("ST", address.getState());
        assertEquals("00000-000", address.getZipCode());
    }

    @Test
    void toDtoMapsAllFields() {
        Address address = Address.create("Rua A", "10", "Centro", "Cidade", "ST", "00000-000");

        AddressDto dto = mapper.toDto(address);

        assertEquals("Rua A", dto.street());
        assertEquals("00000-000", dto.zipCode());
    }

    @Test
    void returnsNullForNullInput() {
        assertNull(mapper.toDomain(null));
        assertNull(mapper.toDto(null));
    }
}
