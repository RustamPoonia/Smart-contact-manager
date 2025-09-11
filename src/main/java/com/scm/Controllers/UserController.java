package com.scm.Controllers;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nimbusds.jose.util.Resource;
import com.scm.configurations.Helper;
import com.scm.entities.User;
import com.scm.forms.MessageForm;
import com.scm.repository.ContactRepository;
import com.scm.services.UserService;


@Controller
@RequestMapping("user")
public class UserController {
	
    @Autowired
    private UserService userService;

     @Autowired
    private ContactRepository contactRepository;


    // @GetMapping("/dashboard")
    // public String userDashboard()
    // {
    //     return "user/dashboard";
    // }

    @GetMapping("/profile")
    public String userProfile(Model model,Authentication authentication)
    {
    	 if(authentication == null) {
			 return null;
		 }
		 String username = Helper.getEmailOfLoggedInUser(authentication);
	     User user=userService.getUserByEmail(username);
		 
         long contactCount = contactRepository.countByUser(user);
         long countfav= contactRepository.countByUser_UserIdAndFavoriteTrue(user.getUserId());

	    	model.addAttribute("username",user.getName());
            model.addAttribute("useremail",user.getEmail());
            model.addAttribute("usermobilenumber",user.getPhoneNumber());
            model.addAttribute("totalcontacts",contactCount);
            model.addAttribute("favcontact",countfav);
        
         return "user/profile";
    }

   
   
}
