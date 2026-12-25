package com.example.demo.services.imple;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.services.registration_service;
@Service
public class registration_serviceimple implements registration_service {
	final registration_repository repo;

	registration_serviceimple(registration_repository repo) {
		this.repo = repo;
	}
	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "successfully inserted";
	}

	@Override
	public String registrations(List<com.example.demo.models.registration> re) {
		repo.saveAll(re);
		return "successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "successfully deleted:"+id;
	}

	@Override
	public String deleyebyemail(String email) {
		repo.deleteByEmail(email);
		return "successfully deleted:"+email;
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "successsfully deleted:"+mobilenumber;
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "successfully deleted:"+username;
	}

	@Override
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id) {
		
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyemail(String email) {
		
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdatabymobilrnumber(Long mobilenumber) {
		
		return repo.findByMobilenumber(mobilenumber);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyusername(String username) {
		
		return repo.findByUsername(username);
	}
	@Override
	public List<registration>getalldetails(){
		return repo.findAll();
	}
	 

}
