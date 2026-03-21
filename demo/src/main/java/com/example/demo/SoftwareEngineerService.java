package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class SoftwareEngineerService {
   
    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    } 

    public List<SoftwareEngineer> getAllSofwareEngineers(){
        return softwareEngineerRepository.findAll();
    }

    public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        if (softwareEngineer == null){
            throw new IllegalArgumentException("You can't insert empty data");
        }else{
            softwareEngineerRepository.save(softwareEngineer);
        }
    }

    public Optional<SoftwareEngineer> getEngineerById(Integer id) {
         return softwareEngineerRepository.findById(id);
    }
}
