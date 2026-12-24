package com.example.todoapp.api;

import java.time.Duration;
import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class HolidayClient {

    private static final String HOLIDAYS_API_URL =
            "https://holidays-jp.github.io/api/v1/date.json";

    private final RestClient restClient = createRestClient();

    public HolidayResult getHolidays() {
        try {
            Map<String, String> holidays = restClient.get()
                    .uri(HOLIDAYS_API_URL)
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, String>>() {});
            return new HolidayResult(holidays == null ? Map.of() : holidays, false);
        } catch (RestClientException exception) {
            return new HolidayResult(Map.of(), true);
        }
    }

    private static RestClient createRestClient() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(3));
        requestFactory.setReadTimeout(Duration.ofSeconds(5));
        return RestClient.builder()
                .requestFactory(requestFactory)
                .build();
    }

    public record HolidayResult(Map<String, String> holidays, boolean unavailable) {
    }
}
