package com.forumhub.api.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    public UserService(UserRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = userRepository.findUserModelByUsername(username);
        return user.map(UserDetailsImp::new)
                .orElseThrow(() -> new UsernameNotFoundException("NOT FOUND"));
    }

    public UserModel save(UserModel userModel){
        if (userRepository.findUserModelByUsername(userModel.getUsername()).isPresent()) {
            throw new RuntimeException("Already exists");
        }
        userModel.setPassword(encoder.encode(userModel.getPassword()));
        return userRepository.save(userModel);
    }
}
