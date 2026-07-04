package com.example.bbltest.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.bbltest.exception.BadRequestException;
import com.example.bbltest.exception.UserNotFoundException;
import com.example.bbltest.model.User;
import com.example.bbltest.repository.UserRepository;
import org.junit.jupiter.api.Test;

class UserServiceTest {

    @Test
    void getAllUsersReturnsSeededUsers() {
        UserService userService = new UserService(new UserRepository());

        assertThat(userService.getAllUsers())
                .hasSize(10)
                .extracting(User::name)
                .contains("Leanne Graham", "Ervin Howell", "Clementine Bauch", "Clementina DuBuque");
    }

    @Test
    void createUserGeneratesId() {
        UserService userService = new UserService(new UserRepository());
        User request = new User(null, "Glenna Reichert", "Delphine",
                "Chaim_McDermott@dana.io", "(775)976-6794 x41206", "conrad.com");

        User createdUser = userService.createUser(request);

        assertThat(createdUser.id()).isEqualTo(11L);
        assertThat(createdUser.name()).isEqualTo("Glenna Reichert");
    }

    @Test
    void createUserRejectsBlankRequiredField() {
        UserService userService = new UserService(new UserRepository());
        User request = new User(null, " ", "Delphine",
                "Chaim_McDermott@dana.io", "(775)976-6794 x41206", "conrad.com");

        assertThatThrownBy(() -> userService.createUser(request))
                .isInstanceOf(BadRequestException.class)
                .hasMessage("Name is required");
    }

    @Test
    void getUserByIdThrowsWhenUserDoesNotExist() {
        UserService userService = new UserService(new UserRepository());

        assertThatThrownBy(() -> userService.getUserById(99L))
                .isInstanceOf(UserNotFoundException.class)
                .hasMessage("User not found");
    }
}
