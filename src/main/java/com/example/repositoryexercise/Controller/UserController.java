package com.example.repositoryexercise.Controller;

import com.example.repositoryexercise.Api.ApiResponse;
import com.example.repositoryexercise.Model.User;
import com.example.repositoryexercise.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    //BASIC CRUD ENDPOINTS
    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
    }


    //EXTRA ENDPOINTS
    @PostMapping("/login/{username}/{password}")
    public ResponseEntity<?> loginUser(@PathVariable String username, @PathVariable String password){
        userService.loginUser(username, password);
        return ResponseEntity.status(200).body(new ApiResponse("User logged in successfully"));
    }

    @GetMapping("/get-role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role){
        return ResponseEntity.status(200).body(userService.getUsersByRole(role));
    }

    @GetMapping("/get-age/{age}")
    public ResponseEntity<?> getUsersOlderThan(@PathVariable Integer age){
        return ResponseEntity.status(200).body(userService.getUsersOlderThan(age));
    }
}
