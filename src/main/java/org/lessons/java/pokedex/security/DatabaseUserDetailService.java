package org.lessons.java.pokedex.security;

import org.lessons.java.pokedex.model.User;
import org.lessons.java.pokedex.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DatabaseUserDetailService implements UserDetailsService {

    private UserRepository userRepository;

    public DatabaseUserDetailService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isEmpty()){
            throw  new UsernameNotFoundException("Username non trovato");
        }

        return new DatabaseUserDetails(userOpt.get());
    }
}
