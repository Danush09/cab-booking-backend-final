package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class RideReviewRequest {
    private Integer rating;
    private String review;
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public String getReview() {
		return review;
	}
	public void setReview(String review) {
		this.review = review;
	}
	@Override
	public String toString() {
		return "RideReviewRequest [rating=" + rating + ", review=" + review + "]";
	}
	public RideReviewRequest(Integer rating, String review) {
		super();
		this.rating = rating;
		this.review = review;
	}
	public RideReviewRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
