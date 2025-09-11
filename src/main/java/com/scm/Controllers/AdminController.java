package com.scm.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.services.AdminService;


@Controller
@RequestMapping("/admin")
public class AdminController {
        
    @Autowired
    private AdminService adminService;

    @GetMapping("/dashboard")
    public String openDashboard(Model model){

        Long totalUsers = adminService.totalUsers();
        Long totalContacts = adminService.totalContacts();

        model.addAttribute("totaluser", totalUsers);
          model.addAttribute("totalcontacts", totalContacts);
        
        return "admin/dashboard";
    }

    @GetMapping("/profile")
    public String openProfile(){

        return "admin/profile";
    }

    @GetMapping("/users")
    public String openUsersPage(){

        return "admin/users";
    }

    @GetMapping("/inbox")
    public String openInbox(){

        return "admin/inbox";
    }

    @GetMapping("/updateUser")
    public String UpdateUserpage(){

        return "admin/updateUser";
    }
    
}
