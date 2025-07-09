package it.cybsec.gestoreHotel.service;

import it.cybsec.gestoreHotel.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User createUser(User user);

    Optional<User> getUserById(Long id);

    List<User> getAllUsers();

    User updateUser(Long id, User updatedUser);

    void deleteUser(Long id);

    Optional<User> getUserByKeycloakId(String keycloakId);

    List<User> findUSerByFilters(Optional<String> userFirstName,
                                 Optional<String> userLastName,
                                 Optional<String> userEmail,
                                 Optional<String> userPhoneNumber,
                                 Optional<String> username);

}
