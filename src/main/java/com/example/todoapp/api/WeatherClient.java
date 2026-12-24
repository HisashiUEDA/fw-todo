package com.example.todoapp.api;

import java.net.URI;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class WeatherClient {

    private static final Logger logger = LoggerFactory.getLogger(WeatherClient.class);

    private static final String WEATHER_API_URL =
            "https://api.open-meteo.com/v1/forecast?latitude=35.68&longitude=139.69"
                    + "&daily=weather_code,temperature_2m_max,temperature_2m_min"
                    + "&timezone=Asia%2FTokyo";

    private final RestClient restClient = createRestClient();

    public WeatherResult getWeather() {
        try {
            Map<String, Object> response = restClient.get()
                    .uri(URI.create(WEATHER_API_URL))
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, Object>>() {});
            if (response == null || !(response.get("daily") instanceof Map<?, ?> daily)) {
                logger.warn("Open-Meteo response did not contain a daily forecast");
                return WeatherResult.unavailableResult();
            }

            List<?> dates = asList(daily.get("time"));
            List<?> codes = asList(daily.get("weather_code"));
            List<?> maximums = asList(daily.get("temperature_2m_max"));
            List<?> minimums = asList(daily.get("temperature_2m_min"));
            if (dates == null || codes == null || maximums == null || minimums == null) {
                logger.warn("Open-Meteo daily response is missing expected weather fields");
                return WeatherResult.unavailableResult();
            }

            Map<String, WeatherDay> weatherByDate = new LinkedHashMap<>();
            int resultCount = Math.min(
                    Math.min(dates.size(), codes.size()), Math.min(maximums.size(), minimums.size()));
            for (int index = 0; index < resultCount; index++) {
                if (dates.get(index) instanceof String date && codes.get(index) instanceof Number code) {
                    weatherByDate.put(date, new WeatherDay(
                            describeWeather(code.intValue()),
                            asDouble(maximums.get(index)),
                            asDouble(minimums.get(index))));
                }
            }
            return new WeatherResult(weatherByDate, false);
        } catch (RestClientException exception) {
            logger.warn("Open-Meteo request failed: {}", exception.getMessage(), exception);
            return WeatherResult.unavailableResult();
        }
    }

    private static List<?> asList(Object value) {
        return value instanceof List<?> list ? list : null;
    }

    private static Double asDouble(Object value) {
        return value instanceof Number number ? number.doubleValue() : null;
    }

    private static String describeWeather(int code) {
        return switch (code) {
            case 0 -> "晴れ";
            case 1 -> "おおむね晴れ";
            case 2 -> "晴れ時々くもり";
            case 3 -> "くもり";
            case 45 -> "霧";
            case 48 -> "着氷性の霧";
            case 51 -> "弱い霧雨";
            case 53 -> "霧雨";
            case 55 -> "強い霧雨";
            case 56 -> "弱い着氷性の霧雨";
            case 57 -> "強い着氷性の霧雨";
            case 61 -> "弱い雨";
            case 63 -> "雨";
            case 65 -> "強い雨";
            case 66 -> "弱い着氷性の雨";
            case 67 -> "強い着氷性の雨";
            case 71 -> "弱い雪";
            case 73 -> "雪";
            case 75 -> "強い雪";
            case 77 -> "あられ";
            case 80 -> "弱いにわか雨";
            case 81 -> "にわか雨";
            case 82 -> "強いにわか雨";
            case 85 -> "弱いにわか雪";
            case 86 -> "強いにわか雪";
            case 95 -> "雷雨";
            case 96 -> "ひょうを伴う雷雨";
            case 99 -> "強いひょうを伴う雷雨";
            default -> "天気不明";
        };
    }

    private static RestClient createRestClient() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(3));
        requestFactory.setReadTimeout(Duration.ofSeconds(5));
        return RestClient.builder()
                .requestFactory(requestFactory)
                .build();
    }

    public record WeatherDay(String description, Double maxTemperature, Double minTemperature) {
    }

    public record WeatherResult(Map<String, WeatherDay> weatherByDate, boolean unavailable) {
        public static WeatherResult unavailableResult() {
            return new WeatherResult(Map.of(), true);
        }
    }
}
