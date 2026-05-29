package com.example.spring_rest_2.demo.service;

import com.example.spring_rest_2.demo.entity.Tourist;
import java.util.List;

public interface ITouristService {

  public String addTourist(Tourist tourist);

  public String updateTourist(Integer id, Double budget);

  public String updateTourist(Tourist tourist);

  public String deleteTourist(Integer id);

  public Tourist getTourist(Integer id);

  public List<Tourist> getAllTourist();
}
