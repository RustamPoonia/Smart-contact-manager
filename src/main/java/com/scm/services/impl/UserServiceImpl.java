package com.scm.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.scm.configurations.Helper;
import com.scm.entities.User;
import com.scm.repository.UserRepository;
import com.scm.services.EmailService;
import com.scm.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepo;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private EmailService emailService;


	private Logger logger= LoggerFactory.getLogger(this.getClass());
	
	@Override
	public User saveUser(User user) {  

		String token = UUID.randomUUID().toString();
		user.setVerificationToken(token);
		User saveduser =userRepo.save(user);
		String link = Helper.getLinkForEmailVerification(token); 
		emailService.sendEmail(saveduser.getEmail(),"Verify Account : Smart Contact Manager" , link);

		return saveduser;

	}

	@Override
	public void deleteUser(String id) {
		userRepo.deleteById(id);
	}

	@Override
	public Optional<User> findByEmail(String email) {
		User user = userRepo.findByEmail(email).orElseThrow( () -> new RuntimeException("User Not Found with Username "+ email));
		return Optional.ofNullable(user);
	}

	@Override
	public List<User> getAllUser() {
		return  userRepo.findAll();
	}

	@Override
	public Optional<User> getUserById(String id) {
		User user =userRepo.findById(id).orElse(null);
		return Optional.ofNullable(user);
	}

	@Override
	public Optional<User> updateUser(User user) {
		 User user1 = userRepo.findByEmail(user.getEmail()).orElseThrow( () -> new RuntimeException("User Not Found with Username "+ user.getEmail()));
		 user1.setName(user.getName());
		 user1.setEmail(user.getEmail());
		 user1.setPhoneNumber(user.getPhoneNumber());
		 user1.setPassword(passwordEncoder.encode(user.getPassword()));
		 user1.setEmailVerified(user.isEmailVerified());
		 user1.setProfilePic(user.getProfilePic());
		 user1.setEnabled(user.isEnabled());
		 user1.setPhoneVerified(user.isPhoneVerified());
//		 user1.setProvider(user.getProvider());
//		 user1.setProviderId(user.getProviderId());
		 
//		 save the updated user
		   User save=userRepo.save(user1);
		 return Optional.ofNullable(save);
	}

	@Override
	public boolean isUserExist(String id) {
        User user1 = userRepo.findById(id).orElse(null); 
		return user1 !=null ? true : false;
	}

	@Override
	public boolean isUserExistByEmail(String email) {
		User user1 = userRepo.findByEmail(email).orElse(null);
		return user1 !=null ? true : false;
	}

	@Override
	public User getUserByEmail(String email) {
		return userRepo.findByEmail(email).orElse(null);
	}

	@Override
	public User findByVerificationToken(String token) {
		  
		return userRepo.findByVerificationToken(token).orElse(null);
	}

}