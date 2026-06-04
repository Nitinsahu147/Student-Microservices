package com.work.AddressService.controller;

import org.springframework.web.bind.annotation.*;

import com.work.AddressService.entity.Address;
import com.work.AddressService.service.AddressService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/address")
@AllArgsConstructor
public class AddressController {

    private AddressService service;

    @GetMapping("/student/{studentId}")
    public Address getByStudentId(
            @PathVariable Long studentId){

        return service.getByStudentId(studentId);
    }

    @PostMapping
    public Address save(
            @RequestBody Address address){

        return service.save(address);
    }
}