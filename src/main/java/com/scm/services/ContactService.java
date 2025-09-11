package com.scm.services;

import java.util.List;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.scm.entities.Contacts;
import com.scm.entities.User;
import com.scm.forms.ContactForm;

public interface ContactService {
    //  Save Contact
    Contacts save(Contacts contact);
    //   Update Contact
    Contacts update(Contacts contact);

    //get Contact
    List<Contacts> getAll();
    
    // get Contact by id
    Contacts getById(String id);

    // Delete contact
    void delete(String id);

    // Phonenumbe rexist or not
    boolean isPhoneNumberExist(String phoneNumber);

    // Search Contact
    List<Contacts> search(String name,String email,String phoneNumber);

    // get contact by userid
    List<Contacts> getByUserId(String userdId);

    Page<Contacts> getByUser(User user,int page,int size,String sortField,String sortDirection);

    // ByteArrayResource exportContacts(String username);


}
