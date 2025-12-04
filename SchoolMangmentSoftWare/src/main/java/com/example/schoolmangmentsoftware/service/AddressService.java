package com.example.schoolmangmentsoftware.service;

import com.example.schoolmangmentsoftware.apiresponse.ApiException;
import com.example.schoolmangmentsoftware.dto.AddressDto;
import com.example.schoolmangmentsoftware.model.Address;
import com.example.schoolmangmentsoftware.model.Teacher;
import com.example.schoolmangmentsoftware.repostiory.AddressRepository;
import com.example.schoolmangmentsoftware.repostiory.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;


    public List<Address> getAllAdreess(){
        return addressRepository.findAll();
    }

    public void AddAddress(AddressDto addressDto){
        Teacher teacher =teacherRepository.findTeacherById(addressDto.getTeacher_id());
        if(teacher == null){
            throw new ApiException("Address Must belong to Teacher");
        }
        Address address = new Address(null , addressDto.getArea(), addressDto.getStreet(), addressDto.getBuildingNumber(), teacher);
        addressRepository.save(address);
    }


    public void updateAddress(AddressDto addressDto){
       Address address= addressRepository.findAddressById(addressDto.getTeacher_id());

       if(address == null){
           throw new ApiException("Adreess Not found ");
       }
       address.setArea(addressDto.getArea());
       address.setBuildingNumber(addressDto.getBuildingNumber());
       address.setStreet(address.getStreet());

       addressRepository.save(address);
    }

    public void deleteAddress(Integer teacherId){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher Not found ");
        }
        Address address = teacher.getAddress();
        if(address == null){
            throw new ApiException("Address Not found ");
        }

        teacher.setAddress(null);
        address.setTeacher(null);

        addressRepository.delete(address);
    }





}
