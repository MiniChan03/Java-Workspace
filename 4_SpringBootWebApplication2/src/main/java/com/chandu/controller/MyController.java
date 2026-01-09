package com.chandu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MyController {
	@RequestMapping("/req1")
	public String homePage()
	{
		return "home";
	}
	@RequestMapping("/aboutUrl1")
	public String aboutPage()
	{
		return "about";
	}
	@RequestMapping("/contact")
	public String contactPge()
	{
		return "contact";
	}
	@RequestMapping("/login")
	public String loginPage()
	{
		return "login";
	}
	@RequestMapping("/register")
	public String registrationPage()
	{
		return "reg";
	}
	
}
