package com.SpringSecurity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
@EnableWebSecurity
public class MyConfig extends WebSecurityConfigurerAdapter{
	//No operation Password Encoder 
//@Bean
//public PasswordEncoder pass() {
//	return 
//			NoOpPasswordEncoder.getInstance(); }
		
//public void configure(AuthenticationManagerBuilder e) throws Exception {
//	e.inMemoryAuthentication().withUser("customer").password("customer@123").roles("customer") }
		//Encryption
//	@Bean
//	public PasswordEncoder pass() {
//	return new BCryptPasswordEncoder(12); }
//	public void configure(AuthenticationManagerBuilder e) throws Exception {
//	e.inMemoryAuthentication().withUser("admin").password("$2a$12$qI87pAYwc2JrDVVmnEskaOzdmmBEWzUSh5WbnyLGR8cs09TO1tO1a").roles("admin"); }

	//Multiple Users
	@Bean
	public PasswordEncoder pass() {
	return new BCryptPasswordEncoder(12); 
	}
	public void configure(AuthenticationManagerBuilder e) throws Exception {
	e.inMemoryAuthentication().withUser("manager").password("$2a$12$.fSS2IIv2zfHz9OhqzWaiuRPUokH/GFjVwKSOTy2uoMTeAb0412T2").roles("manager").and().withUser("admin").password("$2a$12$qI87pAYwc2JrDVVmnEskaOzdmmBEWzUSh5WbnyLGR8cs09TO1tO1a").roles("admin"); }

	public void configure(HttpSecurity e) throws Exception {
		e.authorizeRequests().antMatchers("/manager").hasRole("manager");
		e.authorizeRequests().antMatchers("/admin").hasAnyRole("manager","admin");
		e.authorizeRequests().antMatchers("/customer").permitAll().and().formLogin();
	}
}
