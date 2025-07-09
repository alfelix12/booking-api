package it.cybsec.gestoreHotel.repository;

import it.cybsec.gestoreHotel.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByHotelId(Long hotelId);
    List<Review> findByUserId(Long userId);

    @Query("SELECT AVG(r.reviewRating) FROM Review r WHERE r.hotel.id = :hotelId")
    Double findAverageRatingByHotelId(Long hotelId);

}