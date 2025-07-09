package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.model.Review;
import it.cybsec.gestoreHotel.repository.ReviewRepository;
import it.cybsec.gestoreHotel.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    @Override
    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public Optional<Review> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public Review updateReview(Long id, Review updatedReview) {
        return reviewRepository.findById(id).map(existingReview -> {
            existingReview.setReviewRating(updatedReview.getReviewRating());
            existingReview.setReviewComment(updatedReview.getReviewComment());
            existingReview.setReviewTime(updatedReview.getReviewTime());
            existingReview.setUser(updatedReview.getUser());
            existingReview.setHotel(updatedReview.getHotel());
            return reviewRepository.save(existingReview);
        }).orElseThrow(() -> new RuntimeException("Recensione non trovata con id: " + id));
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    @Override
    public List<Review> getReviewsByHotel(Long hotelId) {
        return reviewRepository.findByHotelId(hotelId);
    }

    @Override
    public List<Review> getReviewsByUser(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

    @Override
    public double calculateAverageRatingForHotel(Long hotelId) {
        Double avg = reviewRepository.findAverageRatingByHotelId(hotelId);
        return avg != null ? avg : 0.0;
    }
}