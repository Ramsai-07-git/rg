package com.example.demo.services;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;
public interface registration_service {
//single data insertion
 public String registration(registration r);
 //multiple data insertion
 public String registrations(List<registration> re);
 //deleting data
 public String deletebyid(Integer id);
 public String deleyebyemail(String email);
 public String deletebymobilenumber(Long mobilenumber);
 public String deletebyusername(String username);
 //fetching data
 public  Optional<registration> registrationdatabyid (Integer id);
 public  registration registrationdatabyemail(String email);
 public registration registrationdatabymobilrnumber(Long mobilenumber);
 public registration registrationdatabyusername(String username);
 public List<registration>getalldetails();
 
 
}
