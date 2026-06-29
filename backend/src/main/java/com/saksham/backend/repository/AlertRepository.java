package com.saksham.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saksham.backend.entity.Alert;

public interface AlertRepository extends JpaRepository<Alert, Integer> {

}