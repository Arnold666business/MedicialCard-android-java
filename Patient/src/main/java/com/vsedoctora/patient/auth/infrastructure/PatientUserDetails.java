package com.vsedoctora.patient.auth.infrastructure;

import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Setter
public class PatientUserDetails implements UserDetails {
    private final String login;
    private final String password;
    private final Long id;

    public PatientUserDetails(String login, String password, Long id) {
        this.id = id;
        this.login = login;
        this.password = password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return login;
    }

    public Long getPatientId() {
        return id;
    }
}
