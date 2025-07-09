package it.cybsec.gestoreHotel.service;

import it.cybsec.gestoreHotel.model.Review;

import java.util.List;
import java.util.Optional;

public interface ReviewService {

    Review createReview(Review review);
    Optional<Review> getReviewById(Long id);
    List<Review> getAllReviews();
    Review updateReview(Long id, Review updatedReview);
    void deleteReview(Long id);
    List<Review> getReviewsByHotel(Long hotelId);
    List<Review> getReviewsByUser(Long userId);
    double calculateAverageRatingForHotel(Long hotelId);

}

