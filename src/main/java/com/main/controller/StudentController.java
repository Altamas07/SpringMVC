package com.main.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class StudentController {
    
	// i am sending data dynamic via Model
	@RequestMapping("/home")
	public String home(Model model) {

		List<String> friends = new ArrayList<>();
		friends.add("Sahil");
		friends.add("Moiez");
		friends.add("Suhana");

		model.addAttribute("name", "Mohammad Altamash khan");
		model.addAttribute("salary", 67000);
		model.addAttribute("id", 23112);
		model.addAttribute("fr", friends);

		System.out.println("This is home url");
		return "home"; // home.jsp
	}
    
	// i am sending dynamic data via ModelAndView
	@RequestMapping("/help")
	public ModelAndView help() {
        
		ModelAndView model = new ModelAndView();
		model.addObject("name", "Altamash khan");
		model.addObject("id",231);
		LocalDateTime now=LocalDateTime.now();
		List<Integer> list=new ArrayList<Integer>();
		list.add(23);
		list.add(12);
		list.add(11);
		model.addObject("list",list);
		model.addObject("time",now);
		model.setViewName("help");
		System.out.println("this is help controller");
		return model;
	}

}
