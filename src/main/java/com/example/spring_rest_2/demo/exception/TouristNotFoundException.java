package com.example.spring_rest_2.demo.exception;

public class TouristNotFoundException extends RuntimeException {
  static final String MESSAGE = "tourist not found with id: ";

  public TouristNotFoundException(Integer id) {
    super(MESSAGE + id);
  }
}
