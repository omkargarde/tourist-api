package com.example.demo_rest_client.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo_rest_client.dto.Tourist;

@Service
public class TouristClientService {
  private final RestTemplate restTemplate;
  private final String BASE_URL = "http://localhost:8080/tourist";

  TouristClientService(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  public String registerTourist(Tourist tourist){
    restTemplate.postForEntity(BASE_URL+"/register", tourist, null)
  }
}
