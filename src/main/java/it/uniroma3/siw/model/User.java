package it.uniroma3.siw.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Objects;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;



    @NotBlank(message = "Lo username è obbligatorio")
    @Column(unique = true, nullable = false)
    private String username;



    @NotBlank(message = "La password è obbligatoria")
    @Size(min = 4, message = "La password deve avere almeno 4 caratteri")
    @Column(nullable = false)
    private String password;   // CIFRATA, mai in chiaro



    @Column(nullable = false)
    private String role;       // "ADMIN" oppure "USER"


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(username);
    }

    // getter e setter
    //id
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    //username
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    //password
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    //role
    public String getRole() {return role;}
    public void setRole(String role) {this.role = role;}
}

