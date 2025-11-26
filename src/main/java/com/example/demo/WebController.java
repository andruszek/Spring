package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    private final ServicePerson service;
    public WebController(ServicePerson service){this.service=service;}

    @GetMapping({"/persons"})
    public String listPeople(Model model){
        model.addAttribute("people",service.getPeople());
        return "list";
    }

    @GetMapping({"/persons/{id}"})
    public String showPerson(@PathVariable("id") int id, Model model){
        model.addAttribute("id",id);
        model.addAttribute("person",service.getPerson(id));
        return "person";
    }

 /*   @GetMapping({"/persons/add"})
    public String addPerson(Model model){
        model.addAttribute("person",new Person("",""));
        return "add";
    }*/

    @GetMapping("/persons/add")
    public String addPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "add";
    }

    @PostMapping("/persons/add")
    public String addPerson(Person person) {
        service.addPerson(person);
        return "redirect:/persons";
    }

    @GetMapping({"/persons/edit/{id}"})
    public String editPerson(@PathVariable("id") int id, Model model){
        model.addAttribute("id",id);
        model.addAttribute("person",service.getPerson(id));
        return "edit";
    }

    @PostMapping("/persons/edit/{id}")
    public String updatePerson(@PathVariable int id, Person person){
        service.setPerson(id, person);
        return "redirect:/persons";
    }

    @GetMapping({"/persons/remove/{id}"})
    public String removePerson(@PathVariable("id") int id, Model model){
        model.addAttribute("id",id);
        model.addAttribute("person",service.getPerson(id));
        return "remove";
    }
    @PostMapping("/persons/remove/{id}")
    public String deletePerson(@PathVariable int id) {
        service.removePerson(id);
        return "redirect:/persons";
    }

}
