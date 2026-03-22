package com.example.login.Service;

import com.example.login.Dto.Studentdto;
import com.example.login.Entity.Student;
import com.example.login.Repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class Studentservice {
    private final StudentRepository repo;

    public String saveUser(Studentdto dto){
        Student s=new Student();
        s.setEmail(dto.getEmail());
        s.setPaswords(dto.getPaswords());
        repo.save(s);
        return "data is save";
    }
}
