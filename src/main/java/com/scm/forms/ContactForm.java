package com.scm.forms;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ContactForm {
	@NotBlank(message = "Name is required")
	private String name;
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid Email Address")
	private String email;
	@NotBlank(message = "Phone Number is required")
	// @Pattern(regexp = "^[0-9][10]$", message = "Invalid Phone Number")
	private String phonenumber;

	private String address;
	private String description;
	private boolean favorite;
	private String websiteLink;
	private String linkedinLink;

	private String picture;
	

	// File velidation
	private MultipartFile contactimage;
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
	// public String getphoneNumber() {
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
	// public String getLinkedinLink() {
	// 	return linkedinLink;
	// }
	// public void setLinkedinLink(String linkedinLink) {
	// 	this.linkedinLink = linkedinLink;
	// }
	// public MultipartFile getProfileimage() {
	// 	return profileimage;
	// }
	// public void setProfileimage(MultipartFile profileimage) {
	// 	this.profileimage = profileimage;
	// }
	
	
}
