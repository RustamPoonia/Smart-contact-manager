package com.scm.Controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.scm.entities.User;
import com.scm.forms.MessageForm;
import com.scm.forms.UserForm;
import com.scm.services.EmailService;
import com.scm.services.UserService;

import jakarta.validation.Valid;

@Controller
public class PageController {

	@Autowired
	private UserService userService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private EmailService emailService;

	User user = new User();

	@GetMapping("/")
	public String openIndexPage() {
		return "home";
	}

	@GetMapping("/about")
	public String openAboutPage() {
		return "about";
	}

	@GetMapping("/services")
	public String openServices() {
		return "services";
	}

	@GetMapping("/contact")
	public String contact() {
		return "contact";
	}

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@GetMapping("/register")
	public String register(Model model) {
		model.addAttribute("userForm", new UserForm());
		return "register";
	}
 	@ModelAttribute("userForm")
 	public UserForm userForm() {
 		return new UserForm();
 	}
	@PostMapping("/do-register")
	public String doregister(@Valid @ModelAttribute UserForm userForm ,BindingResult rBindingResult ,RedirectAttributes redirectAttributes) {
			if(rBindingResult.hasErrors()){
				return "register";
			}
        //    User user = User.builder()
		//    .name(userForm.getName())
		//    .email(userForm.getEmail())
		//    .password(userForm.getPassword())
		//    .phoneNumber(userForm.getPhone())
		// //    .profilePic(null)
		//    .build();
		
		try {
			// Simulate check: email already exists
			if (userService.isUserExistByEmail(userForm.getEmail())) {
				redirectAttributes.addFlashAttribute("error", "Email already exists!");
				return "redirect:/register";
			}
			else{
				

			// User user = new User();
			
    
			user.setName(userForm.getName());
			user.setEmail(userForm.getEmail());
			user.setPhoneNumber(userForm.getPhone());
			user.setPassword(userForm.getPassword());
			user.setProfilePic(null);
			user.setEnabled(false);
			user.setEmailVerified(false);
			user.setRoleList(List.of("ROLE_USER"));
			user.setPassword(passwordEncoder.encode(userForm.getPassword()));
			
			userService.saveUser(user);
			//  System.out.println("User registered successfully: " + user.getEmail());
			redirectAttributes.addFlashAttribute("success", "Registered successfully!");
			redirectAttributes.addFlashAttribute("username", user.getName());
			redirectAttributes.addFlashAttribute("useremail", user.getEmail());
			return "redirect:/verifyEmail";
			}
	
		} 
		catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Something went wrong: " + e.getMessage());
			return "redirect:/register";
		}
		
	}

	

	@GetMapping("/verifyEmail")
	public String verifyAccountpage(Model model)
	{
		model.addAttribute("username",user.getName());
		model.addAttribute("useremail",user.getEmail());
		return "verifypage";
	}

	 @GetMapping("user/sendemail")
    public String sendEmailPge(Model model){

        model.addAttribute("messageform", new MessageForm());
        return "user/sendemailpage";
    }

	@PostMapping("/send-email")
	public String sendEmail(@Valid @ModelAttribute MessageForm messageForm,  RedirectAttributes redirectAttributes){


		String sendTo= messageForm.getSendToEmail();
		String subject = messageForm.getSubject();
		String message = messageForm.getMessage();
		
		boolean emailSent = emailService.sendEmail(sendTo, subject, message);
       
		if(emailSent == true){
			redirectAttributes.addFlashAttribute("success", "Email Sent successfully ");
			return  "redirect:/user/sendemail";
		}
		
		redirectAttributes.addFlashAttribute("error", "Try Again an error occure!");
		return  "redirect:/user/sendemail";
	}
}
