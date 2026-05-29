package com.example.spring_rest_2.demo.service;

import com.example.spring_rest_2.demo.entity.Tourist;
import com.example.spring_rest_2.demo.exception.TouristNotFoundException;
import com.example.spring_rest_2.demo.repo.ITouristRepo;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class TouristService implements ITouristService {

  private final ITouristRepo repoTourist;

  TouristService(ITouristRepo touristRepo) {
    this.repoTourist = touristRepo;
  }

  @Override
  public String addTourist(Tourist tourist) {
    final Tourist touristResponseObject = repoTourist.save(tourist);

    return "Tourist info saved with id: " + touristResponseObject.getId();
  }

  @Override
  public String updateTourist(Integer id, Double budget) {
    final Optional<Tourist> optional = repoTourist.findById(id);

    if (optional.isPresent()) {
      final Tourist touristResponseObject = optional.get();
      touristResponseObject.setBudget(budget);
      repoTourist.save(touristResponseObject);
      return "Tourist budget updated successfully for id: " + id;
    }

    throw new TouristNotFoundException(id);
  }

  @Override
  public String updateTourist(Tourist tourist) {
    final Tourist touristResponseObject =
        repoTourist
            .findById(tourist.getId())
            .orElseThrow(() -> new TouristNotFoundException(tourist.getId()));

    touristResponseObject.setBudget(tourist.getBudget());
    touristResponseObject.setCity(tourist.getCity());
    touristResponseObject.setName(tourist.getName());
    touristResponseObject.setPackageType(tourist.getPackageType());

    repoTourist.save(touristResponseObject);
    return "Tourist budget updated successfully for id: " + tourist.getId();
  }

  @Override
  public String deleteTourist(Integer id) {
    final Tourist touristResponseObject =
        repoTourist.findById(id).orElseThrow(() -> new TouristNotFoundException(id));

    repoTourist.deleteById(touristResponseObject.getId());

    return "Tourist deleted successfully with id: " + touristResponseObject.getId();
  }

  @Override
  public Tourist getTourist(Integer id) {
    final Optional<Tourist> optionalTourist = repoTourist.findById(id);

    if (optionalTourist.isPresent()) {
      return optionalTourist.get();
    }

    throw new TouristNotFoundException(id);
  }

  @Override
  public List<Tourist> getAllTourist() {
    return repoTourist.findAll();
  }
}
