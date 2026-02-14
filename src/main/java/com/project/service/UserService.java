package com.project.service;

import org.springframework.stereotype.Service;

import com.project.models.User;
import com.project.repositories.UserRepository;
import com.project.security.ECCUtil;

import java.security.KeyPair;
import java.util.Base64;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String username, String role) throws Exception {
        KeyPair keyPair = ECCUtil.generateKeyPair();

        User user = new User();
        user.setUsername(username);
        user.setRole(role);
        user.setPublicKey(Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded()));
        user.setPrivateKey(Base64.getEncoder().encodeToString(keyPair.getPrivate().getEncoded()));

        return userRepository.save(user);
    }
}
