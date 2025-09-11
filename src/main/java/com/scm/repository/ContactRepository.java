package com.scm.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.scm.entities.Contacts;
import com.scm.entities.User;
@Repository
public interface ContactRepository extends JpaRepository<Contacts,String> {
    // Custom finder method
    Page<Contacts> findByUser(User user,Pageable pageable);
    
    boolean existsByPhonenumber(String phonenumber);

    long countByUser(User user);

    long countByUser_UserIdAndFavoriteTrue(String userId);


   List<Contacts> findByUser_Email(String email);

    // Custom query method
    @Query("SELECT c FROM Contacts c WHERE c.user.id = :userId") 
    List<Contacts> findByUserId(@Param("userId") String userId);
}
