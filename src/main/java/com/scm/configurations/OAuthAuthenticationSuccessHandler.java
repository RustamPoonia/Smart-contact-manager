package com.scm.configurations;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.scm.entities.AuthProviders;
import com.scm.entities.User;
import com.scm.helper.AppConstants;
import com.scm.repository.UserRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class OAuthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
	
	@Autowired
	private UserRepository userRepo;
	
	Logger logger=LoggerFactory.getLogger(OAuthAuthenticationSuccessHandler.class);
	
		@Override
		public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
		                                     Authentication authentication) throws IOException, ServletException {

	
			OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken) authentication;
			String authorizedClientRegistrationId = oauthToken.getAuthorizedClientRegistrationId();
		    
			DefaultOAuth2User oauthUser = (DefaultOAuth2User) authentication.getPrincipal();
			
			User user = new User();
			
			user.setEmailVerified(true);
			// user.setRoleList{List.of(AppConstants.ROLE_USER)};
			user.setEnabled(true);
			user.setPassword("12345678 ");
			 
		   if(authorizedClientRegistrationId.equalsIgnoreCase("google")){
			   
//			 		        user.setUserId(UUID.randomUUID().toString());
					        user.setEmail(oauthUser.getAttribute("email").toString());
					        user.setName(oauthUser.getAttribute("name").toString());
					        user.setProfilePic(oauthUser.getAttribute("picture").toString());
					        user.setProvider(AuthProviders.GOOGLE);
					        user.setProviderUserId(oauthUser.getName());
		   }
		   else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){
			   
//		         			 user.setUserId(UUID.randomUUID().toString());
			   
				    String email=oauthUser.getAttribute("email") !=null ? 
				    				oauthUser.getAttribute("email").toString() :
				    				oauthUser.getAttribute("login").toString()+"@gmail.com";
							  user.setEmail(email);		
					          user.setName(oauthUser.getAttribute("login").toString());
					          user.setProfilePic(oauthUser.getAttribute("avatar_url").toString());
					          user.setProvider(AuthProviders.GITHUB);
					          user.setProviderUserId(oauthUser.getName());
		   }
//		   else if(authorizedClientRegistrationId.equalsIgnoreCase("linkedin")){
//			   
//		   }
		   else {
			   logger.info("Unknown Provider");
		   }
			
		   User existinguser = userRepo.findByEmail(user.getEmail()).orElse(null);
		   if(existinguser == null) {
			   	userRepo.save(user);
		   }

		    new DefaultRedirectStrategy().sendRedirect(request, response, "/user/profile");
		}


}
