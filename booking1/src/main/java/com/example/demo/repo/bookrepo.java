package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.modal.booking;

@Repository
public interface bookrepo extends JpaRepository<booking, Integer> {

}
