package com.scm.Controllers;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;


import com.scm.entities.Contacts;
import com.scm.services.ContactService;

@RestController
@RequestMapping("/api")
public class ApiController {
    
    @Autowired
    private ContactService contactService;

    @GetMapping("/contacts/{contactid}")
    public Contacts getContact(@PathVariable String contactid){

        return contactService.getById(contactid);
    }

    

// @GetMapping("/user/contact/{id}")
// @ResponseBody
// public ResponseEntity<Contacts> getContact(@PathVariable Long id) {
//      Contacts contact = contactser.findById(id)
//         .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
//     return ResponseEntity.ok(contact);
// }


}
