package br.com.isabellarottoli.todolist.user;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    /*
    Body da requisicao
    http://localhost:8080/users/
     */
    @PostMapping("/")
    public void create( @RequestBody UserModel userModel){
        System.out.println(userModel.getUsername());
    }

}

