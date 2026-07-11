package com.tech_challange.grupo35.infrastructure.persistence.mapper;

import com.tech_challange.grupo35.domain.model.Address;
import com.tech_challange.grupo35.domain.model.User;
import com.tech_challange.grupo35.domain.model.UserType;
import com.tech_challange.grupo35.infrastructure.persistence.entity.AddressEmbeddable;
import com.tech_challange.grupo35.infrastructure.persistence.entity.UserEntity;
import com.tech_challange.grupo35.infrastructure.persistence.entity.UserTypeEntity;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class UserEntityMapperTest {

    private final UserEntityMapper mapper =
            new UserEntityMapper(new UserTypeEntityMapper(), new AddressEntityMapper());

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
        UserTypeEntity typeEntity = new UserTypeEntity();
        typeEntity.setId(UUID.randomUUID());
        typeEntity.setName("CUSTOMER");

        UserEntity entity = new UserEntity();
        entity.setId(UUID.randomUUID());
        entity.setName("João");
        entity.setEmail("joao@email.com");
        entity.setLogin("joao");
        entity.setPassword("senha");
        entity.setAddress(embeddable());
        entity.setCpf("12345678900");
        entity.setLastUpdatedAt(LocalDateTime.now());
        entity.setUserType(typeEntity);

        User user = mapper.toDomain(entity);

        assertEquals("João", user.getName());
        assertEquals("joao@email.com", user.getEmail());
        assertEquals("12345678900", user.getCpf());
        assertEquals("Rua A", user.getAddress().getStreet());
        assertEquals("CUSTOMER", user.getUserType().getName());
    }

    @Test
    void toEntityMapsAllFields() {
        Address address = Address.create("Rua A", "10", "Centro", "Cidade", "ST", "00000-000");
        UserType userType = UserType.reconstitute(UUID.randomUUID(), "CUSTOMER");
        User user = User.reconstitute(UUID.randomUUID(), "João", "joao@email.com", "joao",
                "senha", address, "12345678900", LocalDateTime.now(), userType);

        UserEntity entity = mapper.toEntity(user);

        assertEquals("João", entity.getName());
        assertEquals("joao@email.com", entity.getEmail());
        assertEquals("Rua A", entity.getAddress().getStreet());
        assertEquals("CUSTOMER", entity.getUserType().getName());
    }

    @Test
    void returnsNullForNullInput() {
        assertNull(mapper.toDomain(null));
        assertNull(mapper.toEntity(null));
    }
}
