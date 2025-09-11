package com.scm.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scm.repository.ContactRepository;
import com.scm.repository.UserRepository;
import com.scm.services.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private UserRepository userRepo;
    @Autowired
    private ContactRepository contactRepo;

    @Override
    public Long totalUsers() {

       return userRepo.count();
    }
    
    @Override
    public Long totalContacts() {
        return contactRepo.count();
    }

}
