package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.model.User;
import it.cybsec.gestoreHotel.repository.UserRepository;
import it.cybsec.gestoreHotel.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        return userRepository.findById(id).map(existingUser -> {
            existingUser.setUsername(updatedUser.getUsername());
            existingUser.setUserEmail(updatedUser.getUserEmail());
            existingUser.setUserFirstName(updatedUser.getUserFirstName());
            existingUser.setUserLastName(updatedUser.getUserLastName());
            existingUser.setUserPhoneNumber(updatedUser.getUserPhoneNumber());
            return userRepository.save(existingUser);
        }).orElseThrow(() -> new RuntimeException("Utente non trovato con id: " + id));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public List<User> findUSerByFilters(Optional<String> userFirstName, Optional<String> userLastName,
                                  Optional<String> userEmail, Optional<String> userPhoneNumber,
                                  Optional<String> username) {

        // Passa i parametri o stringa vuota per gestire la ricerca
        return userRepository.findUserByFilters(
                userFirstName.orElse(""),
                userLastName.orElse(""),
                userEmail.orElse(""),
                userPhoneNumber.orElse(""),
                username.orElse("")
        );
    }

    @Override
    public Optional<User> getUserByKeycloakId(String keycloakId) {
        return userRepository.findByKeycloakId(keycloakId);
    }

}
