	package com.scm.configurations;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.context.annotation.Bean;
	import org.springframework.context.annotation.Configuration;
	import org.springframework.security.authentication.AuthenticationProvider;
	import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
	import org.springframework.security.config.annotation.web.builders.HttpSecurity;
	import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
	import org.springframework.security.web.SecurityFilterChain;

	import com.scm.services.CustomUserDetailsService;

	@Configuration
	public class SecurityConfig {
			
		@Autowired
		private CustomUserDetailsService userDetailsService;
		@Autowired
		private OAuthAuthenticationSuccessHandler handler;
		@Autowired
		private CustomSuccessHandler customSuccessHandler;
		
		@Bean
		public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
				http.csrf(csrf -> csrf.disable());
				http.authorizeHttpRequests(authorize ->{
					 authorize.requestMatchers("/admin/**").hasRole("ADMIN");
					authorize.requestMatchers("/user/**").hasRole("USER");
					authorize.anyRequest().permitAll();
				});
				
				http.formLogin(formLogin ->{
					formLogin
						.loginPage("/login")
						.loginProcessingUrl("/authenticate")
						.successHandler(customSuccessHandler) 
						.failureUrl("/login?error=true")
						.usernameParameter("email")
						.passwordParameter("password");
				
				});
				
				http.oauth2Login(oauth -> {
					oauth.loginPage("/login");
					oauth.successHandler(handler);
				});

				http.logout(logout -> {
					logout.logoutUrl("/logout"); // URL to trigger logout
					logout.logoutSuccessUrl("/login?logout=true"); // Redirect after logout
				});
				
			
				return http.build() ;
		}
		
		@Bean
		public AuthenticationProvider authenticationProvider(){
			DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
			provider.setPasswordEncoder(passwordEncoder());
			provider.setUserDetailsService(userDetailsService);
			return provider;
		}
		@Bean
		public BCryptPasswordEncoder passwordEncoder() {
			return new BCryptPasswordEncoder(12);
		}
	}