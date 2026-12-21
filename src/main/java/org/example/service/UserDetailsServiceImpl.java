package org.example.service;

import lombok.Data;
import org.example.entitiies.UserInfo;
import org.example.models.UserinfoDto;
import org.example.repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
@Data
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserDetailsServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserInfo user = userRepo.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException(username);
        }
        return new CustomUserDetails(user);
    }
    public boolean signUp(UserinfoDto userinfoDto) {
        if (Objects.isNull(userinfoDto.getUsername()) || userinfoDto.getUsername().isBlank()
                || Objects.isNull(userinfoDto.getPassword()) || userinfoDto.getPassword().isBlank()) {
            return false;
        }
        if (userRepo.findByUsername(userinfoDto.getUsername()) != null) {
            return false;
        }
        String userId = UUID.randomUUID().toString();
        UserInfo user = new UserInfo();
        user.setUserId(userId);
        user.setUsername(userinfoDto.getUsername());
        user.setPassword(passwordEncoder.encode(userinfoDto.getPassword()));
        userRepo.save(user);
        return true;
    }

    public boolean signupUser(UserinfoDto userinfoDto) {
        return signUp(userinfoDto);
    }
}
