package com.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.main.model.User;
import com.main.service.UserService;

@Controller
public class FormController {

	@Autowired
	private UserService userService;
	
    @RequestMapping("/contact")
    public String showForm() {
        System.out.println("THIS IS FORM URL");
        return "form";
    }

    @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(@ModelAttribute User user ) {
           
    	this.userService.saveUser(user);
    	System.out.println(user);
        return "sucess";
    }
}

/*   old style too much boiler plate code 
 * @RequestMapping(path = "/processform", method = RequestMethod.POST) public
 * String handleForm(
 * 
 * @RequestParam(name="email" , required = true) String userEmail,
 * 
 * @RequestParam("userName") String userName,
 * 
 * @RequestParam("password") String userPassword,
 * 
 * @RequestParam("mobileNumber") String mobileNumber, Model model) {
 * 
 * System.out.println("User email " + userEmail);
 * System.out.println("User userName " + userName);
 * System.out.println("User password " + userPassword);
 * System.out.println("User mobile " + mobileNumber);
 * 
 * model.addAttribute("email",userEmail);
 * model.addAttribute("userName",userName);
 * model.addAttribute("password",userPassword);
 * model.addAttribute("mobileNumber",mobileNumber); return "sucess"; }
 */