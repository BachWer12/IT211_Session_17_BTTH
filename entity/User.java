package org.example.btth.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String username;
    private String password;
    private Boolean status;

    @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(

            name="user_roles",

            joinColumns=@JoinColumn(name="user_id"),

            inverseJoinColumns=@JoinColumn(name="role_id")

    )

    private Set<Role> roles;


}
