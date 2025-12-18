package com.iprq.catchmytrip.repository;

import com.iprq.catchmytrip.model.BookingConfirmation;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BookingRepository extends MongoRepository<BookingConfirmation, String> {
	List<BookingConfirmation> findByUserId(String userId);
}
