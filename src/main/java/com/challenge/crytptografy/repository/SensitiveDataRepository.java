package com.challenge.crytptografy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.challenge.crytptografy.model.SensitiveData;
public interface SensitiveDataRepository extends JpaRepository<SensitiveData, Long> {

}
