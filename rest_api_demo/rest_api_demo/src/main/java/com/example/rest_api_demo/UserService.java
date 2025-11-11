package com.example.rest_api_demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service //Marks this class as a Spring Service Bean (objt)
public class UserService {
    //in_memory storage
    private Map<Long, User> userData = new HashMap<>();

    private Long idCounter = 1L;

    // Create
    public  User createUser(User user) {

        user.setId(idCounter++);
        userData.put(user.getId(),user);
        return user;
    }
                                            // .....output....
                                            //    userData = {
                                            //        1L -> User(1, "ss", "sumi"),
                                            //                2L -> User(2, "aaa", "bbb")
                                            //    }

    // Read all users
    public List<User> getAllUsers() {
        return new ArrayList<>(userData.values());   // Read all users
    }
                                            //.............output
                                            //getAllUsers() → [User(1, "ss", "sumi"), User(2, "aaa", "bbb")
    // read user by id
    public  User getUserById(Long id){
        return  userData.get(id);
    }
//
    // Delete user
    public boolean deleteUser(Long id) {
//        System.out.println("Deleting user with id: " + id);
        return userData.remove(id) != null;
    }
    // Update user
    public User updateUser(Long id, User updatedUser) {
        User existingUser = userData.get(id);
        if (existingUser != null) {
            existingUser.setName(updatedUser.getName());
            existingUser.setEmail(updatedUser.getEmail());
            userData.put(id, existingUser);
            return existingUser;
        }
        return null; // not found
    }
}



