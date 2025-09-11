package com.scm.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.scm.entities.User;
import com.scm.services.UserService;

import ch.qos.logback.core.model.Model;

@Controller
@RequestMapping("/auth")
public class AuthController {
    // Verifing email

    @Autowired
    private UserService userService;
    
@GetMapping("/verify-email")
public String verifyUser(@RequestParam("token") String token ,RedirectAttributes redirectAttributes){
    
    User user = userService.findByVerificationToken(token);

    if(user != null && token.equals(user.getVerificationToken())) {
        user.setEmailVerified(true);
        user.setEnabled(true);
        userService.saveUser(user);
          
        return "redirect:/login?verified=true"; // Redirect instead of returning view
    }

      redirectAttributes.addFlashAttribute("invalid", "User accout not Verified TRY AGAIN");
    return "redirect:/register?error=invalid_token";
}


}
