package com.example.rest_api_demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired    //Automatically create an instance of this class and assign it to this variable
    private UserService userService;   //Inject the service

    //create new user
    @PostMapping("/users")

    public  User createUser(@RequestBody User user){   //@RequestBody -Take the JSON data from the HTTP request body and convert it into a User object.
        //logic to create and return the new user
        return userService.createUser(user);
    }

    // Read all
    @GetMapping("/users")   // @get - read
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Read one
    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {  //extract values from the URL path.It maps the value inside { }
        return userService.getUserById(id);
    }

    // Delete
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        boolean removed = userService.deleteUser(id);
        return removed ? "User deleted successfully" : "User not found";
    }

    // Update
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }


//    public  User createUser()
//    {
//        User u = new User();
//        u.setName("ss");
//        u.setEmail("sumi");
//        return u;   // return hardcoded user
//    }

}
