package com.scm.Controllers;


import java.security.Principal;
import java.util.UUID;

import org.apache.hc.core5.http.HttpHeaders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// import com.nimbusds.jose.util.Resource;
import com.scm.configurations.Helper;
import com.scm.entities.Contacts;
import com.scm.entities.User;
import com.scm.forms.ContactForm;
import com.scm.helper.AppConstants;
import com.scm.services.ContactService;
import com.scm.services.ImageService;
import com.scm.services.UserService;

import jakarta.validation.Valid;
import lombok.var;

@Controller
@RequestMapping("user/contacts")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @Autowired
    private ImageService imageService;
    @Autowired
    private UserService userService;

    Logger loger = LoggerFactory.getLogger(ContactController.class);

    @GetMapping("")
    public String openContacts(Authentication authentication, Model model,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = AppConstants.PAGE_SIZE + "") int size,
            @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {

        String username = Helper.getEmailOfLoggedInUser(authentication);

        User user = userService.getUserByEmail(username);

        Page<Contacts> pageContact = contactService.getByUser(user, page, size, sortBy, direction);

        model.addAttribute("pagecontact", pageContact);
        model.addAttribute("pagesize", AppConstants.PAGE_SIZE);

        return "user/contacts";
    }

    @GetMapping("/add")
    public String addContactview(Model model) {

        model.addAttribute("contactForm", new ContactForm());

        return "user/add_contact";
    }

    @PostMapping("/addcontact")
    public String processcontacts(@Valid @ModelAttribute ContactForm contactForm, BindingResult result,
            Authentication authentication, RedirectAttributes redirectAttributes) {
      
                // Velidating form
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please correct the errors in the form.");
            return "user/add_contact";
        }

        Contacts contact = new Contacts();

        String filename = UUID.randomUUID().toString();

        String username = Helper.getEmailOfLoggedInUser(authentication);
        User user = userService.getUserByEmail(username);

        // Image processing
        String fileURL = imageService.uplodeImage(contactForm.getContactimage(), filename);

        // form ---> contacts

        contact.setName(contactForm.getName());
        contact.setPhonenumber(contactForm.getPhonenumber());
        contact.setAddress(contactForm.getAddress());
        contact.setEmail(contactForm.getEmail());
        contact.setDescription(contactForm.getDescription());
        contact.setPicture(fileURL);
        System.out.println("Image URL: " + fileURL);
        contact.setCloudinaryImagePublicId(filename);
        contact.setFavorite(contactForm.isFavorite());
        contact.setLinkedInLink(contactForm.getLinkedinLink());
        contact.setWebsiteLink(contactForm.getWebsiteLink());

        contact.setUser(user);

        contactService.save(contact);

        redirectAttributes.addFlashAttribute("success", "Contact added successfully!");

        return "redirect:/user/contacts";

    }

    @GetMapping("/update/{contactid}")
    public String updateContactView(@PathVariable String contactid, Model model) {

        var contact = contactService.getById(contactid);

        ContactForm contactform = new ContactForm();
        contactform.setName(contact.getName());
        contactform.setEmail(contact.getEmail());
        contactform.setPhonenumber(contact.getPhonenumber());
        contactform.setAddress(contact.getAddress());
        contactform.setDescription(contact.getDescription());
        contactform.setPicture(contact.getPicture());
        contactform.setFavorite(contact.isFavorite());
        contactform.setLinkedinLink(contact.getLinkedInLink());
        contactform.setWebsiteLink(contact.getWebsiteLink());
        model.addAttribute("contactform", contactform);
        model.addAttribute("contactid", contactid);

        return "/user/update_contact_view";
    }

    @PostMapping("/updatecontact/{contactid}")
    public String updatecontact(@PathVariable String contactid, @ModelAttribute ContactForm contactform,
            RedirectAttributes redirectAttributes) {

        var con = new Contacts();
        con.setId(contactid);
        con.setName(contactform.getName());
        con.setEmail(contactform.getEmail());
        con.setPhonenumber(contactform.getPhonenumber());
        con.setAddress(contactform.getAddress());
        con.setDescription(contactform.getDescription());
        con.setPicture(contactform.getPicture());
        con.setFavorite(contactform.isFavorite());
        con.setLinkedInLink(contactform.getLinkedinLink());
        con.setWebsiteLink(contactform.getWebsiteLink());

        // process image

        var Contact = contactService.update(con);

        redirectAttributes.addFlashAttribute("success", "Contact updated successfully!");

        return "redirect:/user/contacts";
    }

    @GetMapping("/delete/{contactid}")
    public String deleteContact(@PathVariable String contactid) {
        contactService.delete(contactid);
        return "redirect:/user/contacts";
    }

    // @GetMapping("/export-contacts")
    // public ResponseEntity<ByteArrayResource> exportContacts(Principal principal) {
    //     // Generate a CSV or Excel file for the user's contacts
    //     ByteArrayResource resource = contactService.exportContacts(principal.getName());
    //     return ResponseEntity.ok()
    //             .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=contacts.csv")
    //             .contentType(MediaType.parseMediaType("text/csv"))
    //             .body(resource);
    // }
}
