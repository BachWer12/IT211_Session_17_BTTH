package org.example.btth.service;

import lombok.RequiredArgsConstructor;
import org.example.btth.entity.Authority;
import org.example.btth.entity.Role;
import org.example.btth.entity.User;
import org.example.btth.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(
            String username) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow();

        List<GrantedAuthority> authorities =
                new ArrayList<>();

        for (Role role : user.getRoles()) {

            authorities.add(
                    new SimpleGrantedAuthority(
                            role.getRoleName()
                    )
            );

            for (Authority permission :
                    role.getAuthorities()) {

                authorities.add(
                        new SimpleGrantedAuthority(
                                permission.getPermissionName()
                        )
                );
            }
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                authorities
        );
    }
}