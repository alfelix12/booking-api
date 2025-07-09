package it.cybsec.gestoreHotel.repository;

import it.cybsec.gestoreHotel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByKeycloakId(String keycloakId);

    @Query("SELECT u FROM User u WHERE " +
            "(:username IS NULL OR u.username LIKE %:username%) AND " +
            "(:userFirstName IS NULL OR u.userFirstName LIKE %:userFirstName%) AND " +
            "(:userLastName IS NULL OR u.userLastName LIKE %:userLastName%) AND " +
            "(:userEmail IS NULL OR u.userEmail LIKE %:userEmail%) AND " +
            "(:userPhoneNumber IS NULL OR u.userPhoneNumber LIKE %:userPhoneNumber%)")
    List<User> findUserByFilters(
            @Param("username") String username,
            @Param("userFirstName") String userFirstName,
            @Param("userLastName") String userLastName,
            @Param("userEmail") String userEmail,
            @Param("userPhoneNumber") String userPhoneNumber);

}