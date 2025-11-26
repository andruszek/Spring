package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
//@SessionScope

public class ServicePerson {

    private final List<Person> persons=new ArrayList<>();

    @PostConstruct
    public void init(){
        persons.add(new Person("Kacper", "Andruszko"));
        persons.add(new Person("Mateusz", "Andruszko"));
    }

    public List<Person> getPeople(){
        return new ArrayList<>(persons);
    }

    public Person getPerson(int id){
        if(id>=0 && id<persons.size()){
            return persons.get(id);
        }
        return null;
    }

    public Person addPerson(Person person){
        persons.add(person);
        return person;
    }

    public Person setPerson(int id, Person person){
        if(id>=0 && id<persons.size()){
            persons.set(id, person);
            return person;
        }
        return null;
    }

    public Person removePerson(int id){
        if(id>=0 && id<persons.size()){
            return persons.remove(id);
        }
        return null;
    }

}
