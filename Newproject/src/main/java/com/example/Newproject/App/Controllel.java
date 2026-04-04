package com.example.Newproject.App;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class Controllel {
    private Map<Integer,User>userdb=new HashMap<>();

    @PostMapping("/api")
    public ResponseEntity<User> createuser(@RequestBody User user){
        userdb.putIfAbsent(user.getId(), user);
        System.out.println(user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(user);
        return new ResponseEntity<>(user,HttpStatus.CREATED);
    }
    @PutMapping("/api")
    public ResponseEntity<User> updateuser(@RequestBody User user){
        if(!userdb.containsKey(user.getId()))
            return new ResponseEntity<>(user,HttpStatus.NOT_FOUND);
        userdb.put(user.getId(),user);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<User> remove(@PathVariable int id){
        if(!userdb.containsKey(id)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userdb.remove(id);
        System.out.println(userdb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping
    public List<User> getuser(){
        return new ArrayList<>(userdb.values()) ;
    }
}