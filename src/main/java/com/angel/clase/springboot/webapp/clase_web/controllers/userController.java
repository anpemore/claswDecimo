package com.angel.clase.springboot.webapp.clase_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class userController {
    
     @GetMapping("/datils")
     public String datils(Model model){
          model.addAttribute("title", "Springboot julio");
          model.addAttribute("names", "Angel Ramon");          
          model.addAttribute("lastname", "Perez Moreno");
          return "datils";
      }

}
