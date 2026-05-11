package com.example.repositoryexercise.Service;

import com.example.repositoryexercise.Api.ApiException;
import com.example.repositoryexercise.Model.User;
import com.example.repositoryexercise.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    //BASIC CRUD
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user){
        User oldUser = userRepository.findUserById(id);
        if(oldUser == null)
            throw new ApiException("User not found");

        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if(user == null) throw new ApiException("User not found");

        userRepository.delete(user);
    }


    //EXTRA
    public void loginUser(String username, String password){
        User user = userRepository.loginUser(username, password);
        if(user == null) throw new ApiException("Incorrect username and password");
    }

    public List<User> getUsersByRole(String role){
        if(!role.equalsIgnoreCase("admin") && !role.equalsIgnoreCase("user"))
            throw new ApiException("Role must be admin or user only");

        List<User> users = userRepository.getUsersByRole(role);
        if(users.isEmpty()) throw new ApiException("No users found");

        return users;
    }

    public List<User> getUsersOlderThan(Integer age){
        if(age < 0) throw new ApiException("age must be positive number");

        List<User> users = userRepository.getUsersOlderThan(age);
        if(users.isEmpty()) throw new ApiException("No users found");

        return users;
    }
}
