package com.crm_shopping.crm_shopping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm_shopping.crm_shopping.Model.User;

public interface UserRepository extends JpaRepository<User,String>{
      User findByEmail(String email);
}
