package com.example.demo.controller;


import com.example.demo.entity.Phone;
import com.example.demo.repo.PhoneRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/phone")
public class PhoneController {

    @Autowired
    private PhoneRepo phoneRepo;

    //    public PhoneController(PhoneRepo phoneRepo) {
//        this.phoneRepo = phoneRepo;
//    }
    @PostMapping
    public ResponseEntity<Phone> savePhone(@RequestBody Phone phone) {
        Phone save = phoneRepo.save(phone);
        return new ResponseEntity<>(save, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePhone(@PathVariable Integer id) {
        if (phoneRepo.existsById(id)) {
            phoneRepo.deleteById(id);
            return new ResponseEntity<>("Successfully Deleted ...", HttpStatus.OK);
        }
        return new ResponseEntity<>("Not Found Data....", HttpStatus.OK);
    }

    @PutMapping
    public void updatePhone() {
    }

    @GetMapping
    public ResponseEntity<List<Phone>> getAllPhone() {
        List<Phone> all = phoneRepo.findAll();
        return new ResponseEntity<>(all, HttpStatus.OK);


   /* @GetMapping
    public List <Phone> getAllPhone() {
        List<Phone> all = phoneRepo.findAll();
        return all;*/

    }
}
