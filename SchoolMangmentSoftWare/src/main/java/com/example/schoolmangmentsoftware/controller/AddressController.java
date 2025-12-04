package com.example.schoolmangmentsoftware.controller;

import com.example.schoolmangmentsoftware.apiresponse.ApiResponse;
import com.example.schoolmangmentsoftware.dto.AddressDto;
import com.example.schoolmangmentsoftware.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @GetMapping("/get")
    public ResponseEntity<?>getAllAddress(){
        return ResponseEntity.status(200).body(addressService.getAllAdreess());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addAddress(@RequestBody @Valid AddressDto addressDto){
        addressService.AddAddress(addressDto);
        return ResponseEntity.status(200).body(new ApiResponse("Add Succfully"));
    }


    @PutMapping("/update")
    public ResponseEntity<?>updateAddress(@RequestBody @Valid AddressDto addressDto){
        addressService.updateAddress(addressDto);
        return ResponseEntity.status(200).body(new ApiResponse("update Succfully"));
    }



    @DeleteMapping ("/delete/{id}")
    public ResponseEntity<?>deleteAddress(@PathVariable Integer id){
        addressService.deleteAddress(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Succfully"));
    }



}
