package com.tech_challange.grupo35.infrastructure.persistence.mapper;

import com.tech_challange.grupo35.domain.model.Address;
import com.tech_challange.grupo35.infrastructure.persistence.entity.AddressEmbeddable;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AddressEntityMapperTest {

    private final AddressEntityMapper mapper = new AddressEntityMapper();

    private AddressEmbeddable embeddable() {
        AddressEmbeddable e = new AddressEmbeddable();
        e.setStreet("Rua A");
        e.setNumber("10");
        e.setNeighborhood("Centro");
        e.setCity("Cidade");
        e.setState("ST");
        e.setZipCode("00000-000");
        return e;
    }

    @Test
    void toDomainMapsAllFields() {
        Address address = mapper.toDomain(embeddable());

        assertEquals("Rua A", address.getStreet());
        assertEquals("Centro", address.getNeighborhood());
        assertEquals("00000-000", address.getZipCode());
    }

    @Test
    void toEmbeddableMapsAllFields() {
        Address address = Address.create("Rua A", "10", "Centro", "Cidade", "ST", "00000-000");

        AddressEmbeddable e = mapper.toEmbeddable(address);

        assertEquals("Rua A", e.getStreet());
        assertEquals("Cidade", e.getCity());
        assertEquals("00000-000", e.getZipCode());
    }

    @Test
    void returnsNullForNullInput() {
        assertNull(mapper.toDomain(null));
        assertNull(mapper.toEmbeddable(null));
    }
}
