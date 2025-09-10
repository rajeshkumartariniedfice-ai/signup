package org.example.service;

import org.example.dto.LoginDto;
import org.example.dto.UserDto;
import org.example.entity.UserEntity;
import org.example.exception.UserAlreadyExistsException;
import org.example.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

 



@Service
public class UserService {
	
	
	@Autowired
	UserRepository repo;
	
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);

	  public UserEntity registerUser(UserDto dto) {
		  
	        logger.info("Received registration request for email: {}", dto.getGmail());

	        // Check if user already exists
	        UserEntity existingUser = repo.findByGmail(dto.getGmail()).orElse(null);

	        if (existingUser != null) {
	            logger.warn("User with email {} already exists", dto.getGmail());
	            throw new UserAlreadyExistsException(
	                    "User with email " + dto.getGmail() + " already exists"
	            );
	        }

	        // Create new entity from DTO
	        UserEntity user = new UserEntity();
	        user.setFname(dto.getFname());
	        user.setLname(dto.getLname());
	        user.setGmail(dto.getGmail());
	        user.setPassword(dto.getPassword());

	        UserEntity savedUser = repo.save(user);
	        logger.info("User with email {} registered successfully", dto.getGmail());

	        return savedUser;
	    }

	  public String loginUser(LoginDto dto) {
		 UserEntity userByGmail=repo.findByGmail(dto.getGmail()).orElse(null);
		 if(userByGmail==null) {
			  logger.warn("Login failed: Gmail {} not found", dto.getGmail());
		        return "Gmail is incorrect!";
		 }else {
			 UserEntity userByPassword=repo.findByPassword(dto.getPassword()).orElse(null);
			 if(userByPassword==null) {
				 logger.warn("Login failed: Incorrect password for {}", dto.getGmail());
		            return "Password is incorrect!";
			 }else {
				 logger.info("Login successful for {}", dto.getGmail());
		            return "Login successful!";
				 }
		 }
		 
	  }

}
