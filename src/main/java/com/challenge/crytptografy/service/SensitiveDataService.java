package com.challenge.crytptografy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.challenge.crytptografy.model.SensitiveData;
import com.challenge.crytptografy.repository.SensitiveDataRepository;

@Service
public class SensitiveDataService {

    @Autowired
    private SensitiveDataRepository repository;

    public List<SensitiveData> findAll(){
        return repository.findAll();
    }

    public SensitiveData save(SensitiveData data){
        return repository.save(data);
    }

    public Optional<SensitiveData> findById(Long id){
        return repository.findById(id);
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }
    
}
