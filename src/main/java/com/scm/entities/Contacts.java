package com.scm.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contacts {

	@Id
	private String id;
	@Column(name = "name",nullable=false)
	private String name;
	@Column(name = "email")
	private String email;
	@Column(name = "phonenumber", nullable = true)
    private String phonenumber;
	@Column(name = "address")
	private String address;
	private String picture;
	@Column(name = "description",length=1000)
	private String description;
	private boolean favorite=false;
	@Column(name = "websiteLink")
	private String websiteLink;
	@Column(name = "linkedInLink")
	private String linkedInLink;

	private String cloudinaryImagePublicId;   
    
	@ManyToOne
	@JsonIgnore
	private User user;
	
	@OneToMany(mappedBy="contacts", cascade = CascadeType.ALL,fetch = FetchType.EAGER,orphanRemoval=true)
	private List<Socil_links> links=new ArrayList<>();

	// public String getId() {
	// 	return id;
	// }

	// public void setId(String id) {
	// 	this.id = id;
	// }

	// public String getName() {
	// 	return name;
	// }

	// public void setName(String name) {
	// 	this.name = name;
	// }

	// public String getEmail() {
	// 	return email;
	// }

	// public void setEmail(String email) {
	// 	this.email = email;
	// }

	// public String getPhoneNumber() {
	// 	return phoneNumber;
	// }

	// public void setPhoneNumber(String phoneNumber) {
	// 	this.phoneNumber = phoneNumber;
	// }

	// public String getAddress() {
	// 	return address;
	// }

	// public void setAddress(String address) {
	// 	this.address = address;
	// }

	// public String getPicture() {
	// 	return picture;
	// }

	// public void setPicture(String picture) {
	// 	this.picture = picture;
	// }

	// public String getDescription() {
	// 	return description;
	// }

	// public void setDescription(String description) {
	// 	this.description = description;
	// }

	// public boolean isFavorite() {
	// 	return favorite;
	// }

	// public void setFavorite(boolean favorite) {
	// 	this.favorite = favorite;
	// }

	// public String getWebsiteLink() {
	// 	return websiteLink;
	// }

	// public void setWebsiteLink(String websiteLink) {
	// 	this.websiteLink = websiteLink;
	// }

	// public String getLinkedInLink() {
	// 	return linkedInLink;
	// }

	// public void setLinkedInLink(String linkedInLink) {
	// 	this.linkedInLink = linkedInLink;
	// }

	// public User getUser() {
	// 	return user;
	// }

	// public void setUser(User user) {
	// 	this.user = user;
	// }

	// public List<Socil_links> getLinks() {
	// 	return links;
	// }

	// public void setLinks(List<Socil_links> links) {
	// 	this.links = links;
	// }
	
	
}
