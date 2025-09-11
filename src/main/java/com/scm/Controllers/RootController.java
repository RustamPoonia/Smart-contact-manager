package com.scm.Controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.configurations.Helper;
import com.scm.entities.User;
import com.scm.services.UserService;

@ControllerAdvice
public class RootController {
	 @Autowired
     private UserService userService;
	 
	 Logger logger = LoggerFactory.getLogger(UserController.class);
	 
	 @ModelAttribute
	 public void addLoggedInUserInformation(Model model,Authentication authentication) {
		 if(authentication == null) {
			 return;
		 }
		 String username = Helper.getEmailOfLoggedInUser(authentication);
	     User user=userService.getUserByEmail(username);
		 
	    	model.addAttribute("loggedinuser",user);
	 }
}
