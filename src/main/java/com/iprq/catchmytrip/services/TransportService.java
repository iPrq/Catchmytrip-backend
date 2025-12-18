package com.iprq.catchmytrip.services;

import com.iprq.catchmytrip.model.SearchParams;
import com.iprq.catchmytrip.model.TransportOption;
import com.iprq.catchmytrip.model.TransportType;
import com.iprq.catchmytrip.repository.TransportOptionRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class TransportService {

        private final TransportOptionRepository repository;

        public TransportService(TransportOptionRepository repository) {
                this.repository = repository;
                seedIfEmpty();
    }

    public List<TransportOption> search(SearchParams params) {
                List<TransportOption> options = params.type() != null
                                ? repository.findByType(params.type())
                                : List.of();

                return options.stream()
                .filter(option -> matchesRoute(option, params))
                .sorted(Comparator.comparingInt(TransportOption::price))
                .toList();
    }

        private void seedIfEmpty() {
                if (repository.count() > 0) {
                        return;
                }
                List<TransportOption> seed = new ArrayList<>();
                seed.addAll(buildFlights());
                seed.addAll(buildBuses());
                seed.addAll(buildTrains());
                repository.saveAll(seed);
        }

    private boolean matchesRoute(TransportOption option, SearchParams params) {
        String from = normalize(params.from());
        String to = normalize(params.to());
        if (from.isEmpty() && to.isEmpty()) {
            return true;
        }
        String optionFrom = normalize(option.from());
        String optionTo = normalize(option.to());
        boolean fromMatches = from.isEmpty() || optionFrom.contains(from);
        boolean toMatches = to.isEmpty() || optionTo.contains(to);
        return fromMatches && toMatches;
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s*\\(.*?\\)", "")
                .replaceAll("\\s+", " ")
                .replace("bengaluru", "bangalore")
                .replace("madras", "chennai")
                .trim();
    }

    private List<TransportOption> buildFlights() {
        List<TransportOption> flights = new ArrayList<>();
        flights.add(new TransportOption(
                "FL001",
                TransportType.FLIGHT,
                "IndiGo",
                null,
                "Bangalore (BLR)",
                "Kochi (COK)",
                "08:00",
                "11:30",
                "5h 30m",
                11999,
                "INR",
                "Economy",
                45,
                List.of("WiFi", "Meals", "Entertainment", "USB Charging"),
                0,
                true
        ));
        flights.add(new TransportOption(
                "FL002",
                TransportType.FLIGHT,
                "Air India Express",
                null,
                "Bangalore (BLR)",
                "Kochi (COK)",
                "14:15",
                "18:45",
                "6h 30m",
                8999,
                "INR",
                "Economy",
                12,
                List.of("WiFi", "Snacks"),
                1,
                true
        ));
        flights.add(new TransportOption(
                "FL003",
                TransportType.FLIGHT,
                "Vistara",
                null,
                "Bangalore (BLR)",
                "Kochi (COK)",
                "20:00",
                "23:15",
                "5h 15m",
                18999,
                "INR",
                "Business",
                8,
                List.of("WiFi", "Premium Meals", "Lounge Access", "Priority Boarding", "Extra Legroom"),
                0,
                true
        ));
        flights.add(new TransportOption(
                "FL004",
                TransportType.FLIGHT,
                "Akasa Air",
                null,
                "Bangalore (BLR)",
                "Chennai (MAA)",
                "07:30",
                "09:00",
                "1h 30m",
                5499,
                "INR",
                "Economy",
                32,
                List.of("Snacks", "USB Charging"),
                0,
                true
        ));
        flights.add(new TransportOption(
                "FL005",
                TransportType.FLIGHT,
                "IndiGo",
                null,
                "Bangalore (BLR)",
                "Chennai (MAA)",
                "13:00",
                "14:30",
                "1h 30m",
                4999,
                "INR",
                "Economy",
                20,
                List.of("Snacks"),
                0,
                true
        ));
        flights.add(new TransportOption(
                "FL006",
                TransportType.FLIGHT,
                "Air India",
                null,
                "Bangalore (BLR)",
                "Chennai (MAA)",
                "19:30",
                "21:00",
                "1h 30m",
                8999,
                "INR",
                "Business",
                10,
                List.of("Meals", "Lounge Access", "Priority Boarding"),
                0,
                true
        ));
        return flights;
    }

    private List<TransportOption> buildBuses() {
        List<TransportOption> buses = new ArrayList<>();
        buses.add(new TransportOption(
                "BUS001",
                TransportType.BUS,
                "KSRTC Airavat",
                null,
                "Bangalore",
                "Chennai",
                "07:00",
                "11:30",
                "4h 30m",
                699,
                "INR",
                "Standard",
                28,
                List.of("WiFi", "Power Outlets", "Restroom"),
                2,
                true
        ));
        buses.add(new TransportOption(
                "BUS002",
                TransportType.BUS,
                "Parveen Travels",
                null,
                "Bangalore",
                "Chennai",
                "10:30",
                "14:45",
                "4h 15m",
                599,
                "INR",
                "Standard",
                15,
                List.of("WiFi", "Power Outlets"),
                1,
                true
        ));
        buses.add(new TransportOption(
                "BUS003",
                TransportType.BUS,
                "VRL Travels",
                null,
                "Bangalore",
                "Chennai",
                "15:00",
                "19:00",
                "4h 00m",
                999,
                "INR",
                "Premium",
                6,
                List.of("WiFi", "Power Outlets", "Restroom", "Snacks", "Extra Legroom"),
                0,
                true
        ));
        buses.add(new TransportOption(
                "BUS004",
                TransportType.BUS,
                "KSRTC Garuda",
                null,
                "Bangalore",
                "Kochi",
                "21:30",
                "06:00",
                "8h 30m",
                1199,
                "INR",
                "Sleeper",
                18,
                List.of("WiFi", "Power Outlets", "Blankets", "Water Bottle"),
                2,
                true
        ));
        return buses;
    }

    private List<TransportOption> buildTrains() {
        List<TransportOption> trains = new ArrayList<>();
        trains.add(new TransportOption(
                "TR001",
                TransportType.TRAIN,
                "Shatabdi Express",
                null,
                "Bengaluru City",
                "Chennai Central",
                "06:30",
                "09:45",
                "3h 15m",
                1699,
                "INR",
                "Coach",
                52,
                List.of("WiFi", "Cafe Car", "Power Outlets"),
                3,
                true
        ));
        trains.add(new TransportOption(
                "TR002",
                TransportType.TRAIN,
                "Vande Bharat Express",
                null,
                "Bengaluru City",
                "Chennai Central",
                "09:00",
                "11:45",
                "2h 45m",
                2799,
                "INR",
                "Business",
                24,
                List.of("WiFi", "Cafe Car", "Power Outlets", "Extra Legroom", "Quiet Car"),
                1,
                true
        ));
        trains.add(new TransportOption(
                "TR003",
                TransportType.TRAIN,
                "Brindavan Express",
                null,
                "Bengaluru City",
                "Chennai Central",
                "14:00",
                "16:30",
                "2h 30m",
                3799,
                "INR",
                "First Class",
                8,
                List.of("WiFi", "Dining Car", "Power Outlets", "Premium Seats", "Lounge Access", "Complimentary Meals"),
                0,
                true
        ));
        trains.add(new TransportOption(
                "TR004",
                TransportType.TRAIN,
                "InterCity Express",
                null,
                "Bengaluru City",
                "Ernakulam",
                "20:00",
                "05:30",
                "9h 30m",
                1899,
                "INR",
                "Sleeper",
                30,
                                List.of("Power Outlets", "Bedding", "Catering"),
                                6,
                                true
        ));
        return trains;
    }
}
