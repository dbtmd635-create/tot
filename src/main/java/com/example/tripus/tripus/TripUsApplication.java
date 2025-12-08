package com.example.tripus.tripus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class TripUsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TripUsApplication.class, args);
    }

    // 날씨 API 등 외부 요청을 위한 도구 등록
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
