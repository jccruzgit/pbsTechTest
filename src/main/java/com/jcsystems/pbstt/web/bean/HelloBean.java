package com.jcsystems.pbstt.web.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@Named
@RequestScoped
public class HelloBean {

    @Getter @Setter
    private String name;

    public String submit() {
        System.out.println("Hola : " + name);
        return null;
    }
}
