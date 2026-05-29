package com.example.spring_rest_2.demo.repo;

import com.example.spring_rest_2.demo.entity.Tourist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITouristRepo extends JpaRepository<Tourist, Integer> {}
