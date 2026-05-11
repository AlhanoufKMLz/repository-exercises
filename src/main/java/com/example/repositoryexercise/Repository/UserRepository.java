package com.example.repositoryexercise.Repository;

import com.example.repositoryexercise.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer id);

    @Query("SELECT u FROM User u WHERE u.username = ?1 AND u.password = ?2")
    User loginUser(String username, String password);

    @Query("SELECT u FROM User u WHERE u.role = ?1")
    List<User> getUsersByRole(String role);

    @Query("SELECT u FROM User u WHERE u.age >= ?1")
    List<User> getUsersOlderThan(Integer age);
}
