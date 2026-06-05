package dev.loki.HelloWorld.services;

import dev.loki.HelloWorld.models.Users;
import dev.loki.HelloWorld.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

   public Users createuser(Users users){
       return userRepository.save(users);
   }
   public Users getuserbyid(Long id){
       return userRepository.findById(id).orElseThrow(()->new RuntimeException("User Not Found"));
   }
}
