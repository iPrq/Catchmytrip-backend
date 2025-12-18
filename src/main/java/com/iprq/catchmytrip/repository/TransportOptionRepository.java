package com.iprq.catchmytrip.repository;

import com.iprq.catchmytrip.model.TransportOption;
import com.iprq.catchmytrip.model.TransportType;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransportOptionRepository extends MongoRepository<TransportOption, String> {
    List<TransportOption> findByType(TransportType type);
}
