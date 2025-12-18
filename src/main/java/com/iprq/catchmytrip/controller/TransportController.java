package com.iprq.catchmytrip.controller;

import com.iprq.catchmytrip.model.SearchParams;
import com.iprq.catchmytrip.model.TransportOption;
import com.iprq.catchmytrip.model.TransportType;
import com.iprq.catchmytrip.services.TransportService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TransportController {

    private final TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    @PostMapping("/transport/search")
    public List<TransportOption> searchTransport(@Valid @RequestBody SearchParams params) {
        if (params.type() == null) {
            throw new IllegalArgumentException("Transport type is required");
        }
        return transportService.search(params);
    }

    @PostMapping("/flights/search")
    public List<TransportOption> searchFlights(@Valid @RequestBody SearchParams params) {
        SearchParams request = overrideType(params, TransportType.FLIGHT);
        return transportService.search(request);
    }

    @PostMapping("/buses/search")
    public List<TransportOption> searchBuses(@Valid @RequestBody SearchParams params) {
        SearchParams request = overrideType(params, TransportType.BUS);
        return transportService.search(request);
    }

    @PostMapping("/trains/search")
    public List<TransportOption> searchTrains(@Valid @RequestBody SearchParams params) {
        SearchParams request = overrideType(params, TransportType.TRAIN);
        return transportService.search(request);
    }

    private SearchParams overrideType(SearchParams params, TransportType type) {
        return new SearchParams(type, params.from(), params.to(), params.date(), params.passengers(), params.returnDate());
    }
}
