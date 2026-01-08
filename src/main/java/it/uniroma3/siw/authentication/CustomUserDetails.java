package it.uniroma3.siw.authentication;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import it.uniroma3.siw.model.Credentials;

public class CustomUserDetails implements UserDetails, OAuth2User {

    private static final long serialVersionUID = 1L;

    private Credentials credentials;
    private Map<String, Object> attributes;

    public CustomUserDetails(Credentials credentials) {
        this.credentials = credentials;
    }

    public CustomUserDetails(Credentials credentials, Map<String, Object> attributes) {
        this.credentials = credentials;
        this.attributes = attributes;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(credentials.getRole()));
    }

    @Override
    public String getPassword() {
        return credentials.getPassword();
    }

    @Override
    public String getUsername() {
        return credentials.getUsername();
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

    // OAuth2User methods
    @Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public String getName() {
        if (credentials.getMembro() != null) {
            return credentials.getMembro().getNome();
        }
        return credentials.getUsername();
    }

    // Helper methods
    public Credentials getCredentials() {
        return credentials;
    }

    public Long getMembroId() {
        return credentials.getMembro() != null ? credentials.getMembro().getId() : null;
    }
}
