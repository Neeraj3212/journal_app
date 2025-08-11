package net.engineeringdigest.journalapp.controller;

import net.engineeringdigest.journalapp.entity.User;
import net.engineeringdigest.journalapp.repository.UserRepo;
import net.engineeringdigest.journalapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserControllerV2 {

    private final UserService userService;
    private final UserRepo userRepo;

    @Autowired
    public UserControllerV2(UserService userService, UserRepo userRepo) {
        this.userService = userService;
        this.userRepo = userRepo;
    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userIdDb = userService.findByUserName(userName);
        userIdDb.setUserName(user.getUserName());
        userIdDb.setPassword(user.getPassword());
        userService.saveNewEntry(userIdDb);
        return ResponseEntity.status(HttpStatus.OK).body("User Updated Successfully");

    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserByUserName() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepo.deleteByUserName(authentication.getName());
        return ResponseEntity.status(HttpStatus.OK).body("User Deleted Successfully");

    }


}
