package com.tech_challange.grupo35.application.mapper;

import com.tech_challange.grupo35.application.dto.AddressDto;
import com.tech_challange.grupo35.application.dto.CreateUserRequest;
import com.tech_challange.grupo35.application.dto.UpdateUserRequest;
import com.tech_challange.grupo35.domain.model.Address;
import com.tech_challange.grupo35.domain.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class UserMapperTest {

    private final UserMapper mapper = new UserMapper(new AddressMapper());

    private AddressDto addressDto() {
        return new AddressDto("Rua A", "10", "Centro", "Cidade", "ST", "00000-000");
    }

    @Test
    void toModelMapsAllFields() {
        CreateUserRequest request =
                new CreateUserRequest("João", "joao@email.com", "joao", "senha123", addressDto(), "12345678900");

        User user = mapper.toModel(request);

        assertEquals("João", user.getName());
        assertEquals("joao@email.com", user.getEmail());
        assertEquals("joao", user.getLogin());
        assertEquals("senha123", user.getPassword());
        assertEquals("12345678900", user.getCpf());
        assertEquals("Rua A", user.getAddress().getStreet());
    }

    @Test
    void updateModelMutatesExistingUser() {
        Address address = Address.create("Rua A", "10", "Centro", "Cidade", "ST", "00000-000");
        User user = User.create("João", "joao@email.com", "joao", "senha123", address, "12345678900");
        UpdateUserRequest request = new UpdateUserRequest(
                "João Atualizado", "novo@email.com", "novoLogin",
                new AddressDto("Av. B", "20", "Bairro", "Cidade", "ST", "11111-111"), "99999999999");

        User result = mapper.updateModel(user, request);

        assertSame(user, result);
        assertEquals("João Atualizado", user.getName());
        assertEquals("novo@email.com", user.getEmail());
        assertEquals("novoLogin", user.getLogin());
        assertEquals("99999999999", user.getCpf());
        assertEquals("Av. B", user.getAddress().getStreet());
    }
}
