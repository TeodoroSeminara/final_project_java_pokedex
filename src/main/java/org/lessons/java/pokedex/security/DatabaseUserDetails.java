package org.lessons.java.pokedex.security;

import org.jspecify.annotations.Nullable;
import org.lessons.java.pokedex.model.Role;
import org.lessons.java.pokedex.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class DatabaseUserDetails implements UserDetails {

    private final User user;

    public DatabaseUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority> authoritySet = new HashSet<>();
        for (Role userRole : user.getRoles()){
            authoritySet.add(new SimpleGrantedAuthority(userRole.getName()));
        };
        return authoritySet ;
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPassword() ;
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
