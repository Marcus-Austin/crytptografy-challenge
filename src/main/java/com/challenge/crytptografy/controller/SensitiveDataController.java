package com.challenge.crytptografy.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.challenge.crytptografy.model.SensitiveData;
import com.challenge.crytptografy.service.SensitiveDataService;
@RestController
@RequestMapping("/api/sensitive-data")
public class SensitiveDataController {

    @Autowired
    private SensitiveDataService service;

    @GetMapping
    public List<SensitiveData> getAllSensitiveData() {
        return service.findAll();
    }

    @PostMapping
    public SensitiveData createSensitiveData(@RequestBody SensitiveData data) {
        return service.save(data);
    }

    @GetMapping("/{id}")
    public SensitiveData getSensitiveDataById(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteSensitiveData(@PathVariable Long id) {
        service.deleteById(id);
    }

}