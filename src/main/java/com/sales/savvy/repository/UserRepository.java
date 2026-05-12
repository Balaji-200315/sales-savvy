package com.sales.savvy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sales.savvy.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}