package com.example.demo.repositories;

import com.example.demo.entity.CharityBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CharityBoxRepository extends JpaRepository<CharityBox, Long> {
    List<CharityBox> findAllByStatus(String status);
}
