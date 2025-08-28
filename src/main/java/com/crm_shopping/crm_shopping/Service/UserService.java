package com.crm_shopping.crm_shopping.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.User;
import com.crm_shopping.crm_shopping.Repository.UserRepository;

@Service
public class UserService {
    @Autowired
       private UserRepository repo;

        public List<User> getAll() {
        return repo.findAll();
    }

     public User findByEmail(String email) {
        return repo.findByEmail(email);
    }

    public void updateLastLogin(String email) {
        User user = repo.findByEmail(email);
        if (user != null) {
            user.setLastLogin(LocalDateTime.now());
            user.setLoginStatus("Active");
            repo.save(user);
        }
    }

    
    public void save(User user) {
        repo.save(user);
    }

     public void deactivate(String userId) {
        User user = repo.findById(userId).orElse(null);
        if (user != null) {
            user.setLoginStatus("Inactive");
            repo.save(user);
        }
    }
}
