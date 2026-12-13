package ru.petproect.marketplace.entiry.user;

import javax.swing.plaf.synth.Region;
import java.util.Set;

public abstract class Account {
    private Integer id;
    private String login;
    private String email;
    private String password;
    private String region;
    private Set<AccountRole> role;
}
