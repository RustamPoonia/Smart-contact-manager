package com.scm.services;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.scm.entities.Contacts;
import com.scm.entities.User;
import com.scm.forms.ContactForm;
import com.scm.repository.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService{
   
    @Autowired
    private ContactRepository contactRepo;
    
    @Override
    public Contacts save(Contacts contact) {
        String contactId = UUID.randomUUID().toString();
        contact.setId(contactId);
        return contactRepo.save(contact);
    }

    @Override
    public Contacts update(Contacts contact) {

         var existingcontact = contactRepo.findById(contact.getId()).orElseThrow(()-> new RuntimeException("Contact not found"));
            
            existingcontact.setName(contact.getName());
            existingcontact.setEmail(contact.getEmail());
            existingcontact.setPhonenumber(contact.getPhonenumber());
            existingcontact.setAddress(contact.getAddress());
            existingcontact.setDescription(contact.getDescription());
            existingcontact.setPicture(contact.getPicture());
            existingcontact.setFavorite(contact.isFavorite());
            existingcontact.setLinkedInLink(contact.getLinkedInLink());
            existingcontact.setWebsiteLink(contact.getWebsiteLink());
            existingcontact.setCloudinaryImagePublicId(contact.getCloudinaryImagePublicId());
           return  contactRepo.save(existingcontact); 
       

    }

    @Override
    public List<Contacts> getAll() {
        
        return contactRepo.findAll();
    }

    @Override
    public Contacts getById(String id) {
       return contactRepo.findById(id).orElseThrow(() -> new RuntimeException("User Not found By Id"+id)) ;
    }

    @Override
    public void delete(String id) {
        contactRepo.deleteById(id);
    }

    @Override
    public List<Contacts> search(String name, String email, String phoneNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'search'");
    }

    @Override
    public List<Contacts> getByUserId(String userdId) {
       return contactRepo.findByUserId(userdId);
    }
    @Override
    public boolean isPhoneNumberExist(String phoneNumber) {
        return contactRepo.existsByPhonenumber(phoneNumber);
    }

    @Override
    public Page<Contacts> getByUser(User user, int page,int size,String sortBy , String direction) {
        
        Sort sort = direction.equals("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        var pageable = PageRequest.of(page, size, sort);  
        
        return contactRepo.findByUser(user,pageable);
    }

//     @Override
// public ByteArrayResource exportContacts(String username) {
//     List<Contacts> contacts = contactRepo.findByUser_Username(username);
//     StringBuilder csv = new StringBuilder("Name,Email,Phone,Description\n");

//     for (Contacts c : contacts) {
//         csv.append(c.getName()).append(",")
//            .append(c.getEmail()).append(",")
//            .append(c.getPhonenumber()).append(",")
//            .append("\"").append(c.getDescription().replace("\"", "\"\"")).append("\"\n");
//     }

//     byte[] data = csv.toString().getBytes(StandardCharsets.UTF_8);
//     return new ByteArrayResource(data);
// }

}
