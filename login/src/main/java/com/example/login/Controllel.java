package com.example.login;

import com.example.login.Dto.Studentdto;
import com.example.login.Service.Studentservice;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor
@RestController
@RequestMapping(("/user"))
public class Controllel {
    private final Studentservice service;

    @PostMapping("/save")
    public String save (@RequestBody Studentdto dto){
        return service.saveUser(dto);
    }
}
