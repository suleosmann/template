package dev.sule.template.models.entities.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.sule.template.models.entities.BaseEntity;
import dev.sule.template.models.entities.authorization.Role;
import dev.sule.template.models.enums.definitions.StatusEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    @Column(name="email", unique = true)
    private String email;

    @Column(name="phone")
    private String phone;

    @JsonIgnore
    @Column(name="password")
    private String password;

    @Column(name="status")
    private StatusEnum status;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name="user_id"),
            inverseJoinColumns = @JoinColumn(name="role_id")
    )
    @JsonIgnore
    private Set<Role> roles;

    @JsonIgnore
    @Column(name="otp")
    private Integer otp;

    @JsonIgnore
    @Column(name="otp_expiry")
    private Timestamp otpExpiry;

    @Column(name="email_verified_at")
    private LocalDateTime emailVerifiedAt;

    @Column(name="phone_verified_at")
    private LocalDateTime phoneVerifiedAt;

    @JsonIgnore
    @Column(name="tries")
    private Integer tries;
}