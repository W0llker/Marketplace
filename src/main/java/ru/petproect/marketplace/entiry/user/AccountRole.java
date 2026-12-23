package ru.petproect.marketplace.entiry.user;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

public enum AccountRole {
    USER,
    BOOSTER,
    MANAGER;

    public SimpleGrantedAuthority toAuthority() {
        return new SimpleGrantedAuthority("ROLE_" + this.name());
    }
}
