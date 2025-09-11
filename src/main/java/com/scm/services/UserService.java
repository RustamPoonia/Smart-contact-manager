package com.scm.services;

import java.util.List;
import java.util.Optional;

import com.scm.entities.User;

public interface UserService {
	User saveUser(User user);

	Optional<User> getUserById(String id);

	Optional<User> updateUser(User user);
	
	User getUserByEmail(String email);

	void deleteUser(String id);

	boolean isUserExist(String id);

	boolean isUserExistByEmail(String email);

	Optional<User> findByEmail(String email);

	List<User> getAllUser();

	User findByVerificationToken(String token);

}
