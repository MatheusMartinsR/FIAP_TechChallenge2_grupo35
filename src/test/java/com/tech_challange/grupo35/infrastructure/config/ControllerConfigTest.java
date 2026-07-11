package com.tech_challange.grupo35.infrastructure.config;

import com.tech_challange.grupo35.adapters.presenter.MenuItemPresenter;
import com.tech_challange.grupo35.adapters.presenter.RestaurantPresenter;
import com.tech_challange.grupo35.adapters.presenter.UserPresenter;
import com.tech_challange.grupo35.adapters.presenter.UserTypePresenter;
import com.tech_challange.grupo35.application.port.in.AssignUserType;
import com.tech_challange.grupo35.application.port.in.ChangePassword;
import com.tech_challange.grupo35.application.port.in.CreateMenuItem;
import com.tech_challange.grupo35.application.port.in.CreateRestaurant;
import com.tech_challange.grupo35.application.port.in.CreateUser;
import com.tech_challange.grupo35.application.port.in.CreateUserType;
import com.tech_challange.grupo35.application.port.in.DeleteMenuItem;
import com.tech_challange.grupo35.application.port.in.DeleteRestaurant;
import com.tech_challange.grupo35.application.port.in.DeleteUser;
import com.tech_challange.grupo35.application.port.in.DeleteUserType;
import com.tech_challange.grupo35.application.port.in.FindUsersByName;
import com.tech_challange.grupo35.application.port.in.GetAllRestaurants;
import com.tech_challange.grupo35.application.port.in.GetAllUserTypes;
import com.tech_challange.grupo35.application.port.in.GetMenuItemById;
import com.tech_challange.grupo35.application.port.in.GetMenuItemsByRestaurant;
import com.tech_challange.grupo35.application.port.in.GetRestaurantById;
import com.tech_challange.grupo35.application.port.in.GetUserTypeById;
import com.tech_challange.grupo35.application.port.in.GetUserTypeByName;
import com.tech_challange.grupo35.application.port.in.LoginUser;
import com.tech_challange.grupo35.application.port.in.UpdateMenuItem;
import com.tech_challange.grupo35.application.port.in.UpdateRestaurant;
import com.tech_challange.grupo35.application.port.in.UpdateUser;
import com.tech_challange.grupo35.application.port.in.UpdateUserType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class ControllerConfigTest {

    private final ControllerConfig config = new ControllerConfig();

    @Test
    void createsUserTypeController() {
        assertNotNull(config.userTypeController(
                mock(CreateUserType.class), mock(GetAllUserTypes.class), mock(GetUserTypeById.class),
                mock(GetUserTypeByName.class), mock(UpdateUserType.class), mock(DeleteUserType.class),
                mock(UserTypePresenter.class)));
    }

    @Test
    void createsUserController() {
        assertNotNull(config.userController(
                mock(CreateUser.class), mock(UpdateUser.class), mock(ChangePassword.class),
                mock(DeleteUser.class), mock(FindUsersByName.class), mock(LoginUser.class),
                mock(AssignUserType.class), mock(UserPresenter.class)));
    }

    @Test
    void createsRestaurantController() {
        assertNotNull(config.restaurantController(
                mock(CreateRestaurant.class), mock(GetAllRestaurants.class), mock(GetRestaurantById.class),
                mock(UpdateRestaurant.class), mock(DeleteRestaurant.class), mock(RestaurantPresenter.class)));
    }

    @Test
    void createsMenuItemController() {
        assertNotNull(config.menuItemController(
                mock(CreateMenuItem.class), mock(GetMenuItemsByRestaurant.class), mock(GetMenuItemById.class),
                mock(UpdateMenuItem.class), mock(DeleteMenuItem.class), mock(MenuItemPresenter.class)));
    }
}
