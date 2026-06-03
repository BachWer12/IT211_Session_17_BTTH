package org.example.btth.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "roles")
@Getter
@Setter
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;

    @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(

            name="role_authorities",

            joinColumns=@JoinColumn(name="role_id"),

            inverseJoinColumns=@JoinColumn(name="authority_id")

    )

    private Set<Authority> authorities;


}
