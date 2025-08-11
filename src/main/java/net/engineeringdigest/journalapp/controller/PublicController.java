package net.engineeringdigest.journalapp.controller;

import net.engineeringdigest.journalapp.entity.User;
import net.engineeringdigest.journalapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {



    private final UserService userService;

    @Autowired
    public PublicController(UserService userService) {
        this.userService = userService;
    }




    @GetMapping("/health-check")
    public String healthCheck()  {
    return "OK";
    }


    @PostMapping("/create-user")
    public boolean createUser(@RequestBody User user) {
        userService.saveNewEntry(user);
        return true;
    }
}
