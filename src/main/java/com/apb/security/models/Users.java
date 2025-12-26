/**
 *
 */
package com.apb.security.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.ManyToAny;

import java.util.HashSet;
import java.util.Set;

/**
 *
 */
@Table(name = "Users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "username"),
                @UniqueConstraint(columnNames = "email")
        })
@Entity
public class Users {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;


    @Size(max = 20)
    private String username;


    @Size(max = 60)
    private String email;


    @Size(max = 120)
    private String password;


    @ManyToAny(fetch = FetchType.LAZY)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Roles> roles = new HashSet<>();


    public Users() {
        // TODO Auto-generated constructor stub
    }


    public Users(Long id, @Size(max = 20) String username, @Size(max = 60) String email,
                 @Size(max = 120) String password, Set<Roles> roles) {
        super();
        Id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }


    public Long getId() {
        return Id;
    }


    public void setId(Long id) {
        Id = id;
    }


    public String getUsername() {
        return username;
    }


    public void setUsername(String username) {
        this.username = username;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public Set<Roles> getRoles() {
        return roles;
    }


    public void setRoles(Set<Roles> roles) {
        this.roles = roles;
    }


}
