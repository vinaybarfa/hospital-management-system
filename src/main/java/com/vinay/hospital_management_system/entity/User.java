package com.vinay.hospital_management_system.entity;

import com.vinay.hospital_management_system.entity.Type.AuthProviderType;
import com.vinay.hospital_management_system.entity.Type.RoleType;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_user",indexes = {
        @Index(name = "idx_provider_id_provider_type",columnList = "providerId, providerType")
})
public class User implements UserDetails {  // When we implement UserDetails then It will use Dao       AuthenticationProvider

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(unique = true, nullable = false)
    private String username;
    private String password;

    private String providerId;

    @Enumerated(EnumType.STRING)
    private AuthProviderType providerType;

    @Enumerated(EnumType.STRING)
    @ElementCollection(fetch = FetchType.EAGER)
    Set<RoleType> roles = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)   // Here When we fetch the user then they automatically get the USER-ROLE
    @Enumerated(EnumType.STRING)
    Set<RoleType> roleTypes = new HashSet<>();

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
////        return roles.stream()
////                .map(roleType -> new SimpleGrantedAuthority("ROLE_"+roleType.name())).collect(Collectors.toSet());
//
//        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
//        roles.forEach(
//                role -> {
//                    Set<SimpleGrantedAuthority> permission = RolePermissionMapping.getAuthoritiesForRoleCorrespondingToPermission(role);
//                        authorities.addAll(permission);
//                        authorities.add(new SimpleGrantedAuthority("ROLE_" + role.name()));
//
//                });
//        return authorities;
//
//    }

}
