package com.example.spring_rest_2.demo.controller;

import com.example.spring_rest_2.demo.entity.Tourist;
import com.example.spring_rest_2.demo.service.ITouristService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tourist")
@Tag(name = "Tourist controller", description = "APIs for managing tourists")
public class TouristController {
  private final ITouristService touristService;

  TouristController(ITouristService touristService) {
    this.touristService = touristService;
  }

  @PostMapping("/register")
  @Operation(
      summary = "Register a new tourist",
      description = "Creates a new tourist record and returns a confirmation message")
  public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist) {

    final String response = touristService.addTourist(tourist);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @PatchMapping("/updateBudget/{id}/{budget}")
  @Operation(
      summary = "Update a tourist's budget",
      description =
          "Updates the budget for an existing tourist using the tourist ID and new budget value")
  public ResponseEntity<String> updateTouristBudget(
      @PathVariable("id") Integer id, @PathVariable("budget") Double budget) {

    String response = touristService.updateTourist(id, budget);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @PutMapping("/updateTourist")
  @Operation(
      summary = "Update tourist details",
      description = "Updates the details of an existing tourist using the provided tourist payload")
  public ResponseEntity<String> updateTouristInfo(@RequestBody Tourist tourist) {

    String response = touristService.updateTourist(tourist);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @DeleteMapping("/deleteTourist/{id}")
  @Operation(
      summary = "Delete a tourist",
      description = "Deletes the tourist identified by the provided ID")
  public ResponseEntity<String> deleteTourist(@PathVariable("id") Integer id) {

    String response = touristService.deleteTourist(id);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/getAllTourists")
  @Operation(
      summary = "Fetch all tourists",
      description = "Retrieves the full list of tourists currently stored in the system")
  public ResponseEntity<List<Tourist>> getAllTourist() {

    return new ResponseEntity<>(touristService.getAllTourist(), HttpStatus.OK);
  }
}
