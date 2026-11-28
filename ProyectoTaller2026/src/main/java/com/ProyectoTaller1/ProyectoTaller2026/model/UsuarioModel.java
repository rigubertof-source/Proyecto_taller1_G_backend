package com.ProyectoTaller1.ProyectoTaller2026.model;


import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuarios")
public class UsuarioModel implements UserDetails {

    
	@Id
    @NotBlank
    @Column(unique = true, nullable = false)
    private String login;

    @NotBlank
    @Column(nullable = false)
    private String passwd;

    
    @Column(nullable = false)
    private int estado;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codper", referencedColumnName = "codper", nullable = false, unique = true)
    @JsonIgnore         
    @ToString.Exclude
    private PersonasModel persona;
    
    @ManyToMany
    @JoinTable(
        name = "rolusu",
        joinColumns = @JoinColumn(name = "login"),      
        inverseJoinColumns = @JoinColumn(name = "codr") 
    )
    private Set<RolesModel> roles;
    
    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<MprestamoModel> prestamos;
    
    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }
    
    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<MdevolModel> mdevol;
    
    @OneToMany(mappedBy = "PerResp", fetch = FetchType.LAZY)
    private List<EjemplaresModel> ejemplaresRegistrados;

    @OneToMany(mappedBy = "perAnula", fetch = FetchType.LAZY)
    private List<EjemplaresModel> ejemplaresAnulados;
    
    @Override
    @JsonIgnore
    public boolean isAccountNonExpired() {
        return true;
    }

   @Override
   @JsonIgnore
    public boolean isAccountNonLocked() {
        return true;
    }
    @Override
    @JsonIgnore
    public boolean isCredentialsNonExpired() {
        return true;
    }
	@Override
	@JsonIgnore
	public @Nullable String getPassword() {
		return this.passwd;
	}
	@Override
	@JsonIgnore
	public String getUsername() {
		return this.login;
	}

  
}
