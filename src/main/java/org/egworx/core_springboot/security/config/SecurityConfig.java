package org.egworx.core_springboot.security.config;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.nimbusds.jose.jwk.source.ImmutableSecret;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Enables @PreAuthorize annotations
public class SecurityConfig {
	@Value("${spring.security.jwt.secret-key}")
    private String jwtSecret;
	
	private static final String[] SWAGGER_WHITELIST = {
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-resources/**",
            "/swagger-ui.html"
    };
	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF since REST APIs are stateless
            .csrf(csrf -> csrf.disable())
            
            // Configure endpoint authorization rules
            .authorizeHttpRequests(auth -> auth
        		// Allow Swagger without login
            	.requestMatchers(SWAGGER_WHITELIST).permitAll()
            	
            	// Allow Kafka related requests
            	.requestMatchers("/kafka/**").permitAll()
            	
            	// CoreController endpoints
                .requestMatchers("/core/v1/auth/**", "/core/v1/public/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/core/v1/operation/**").hasAnyRole("USER", "ADMIN")
                //.requestMatchers(HttpMethod.POST, "/core/v1/operation/**").hasRole("USER")
                
                // FeatureController endpoints
                .requestMatchers("/feature/v1/**").permitAll()
                
                // SpringFeatureController
                .requestMatchers(HttpMethod.GET, "/spring-feature/v1/**").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            
            // Enforce stateless sessions (no HTTP session created)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Enable HTTP Basic authentication
            //.httpBasic(Customizer.withDefaults());
            
            // Enable built-in JWT validation
            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())/*Customizer.withDefaults()*/)
            );

        return http.build();
    }
    
    @Bean
    public JwtEncoder jwtEncoder() {
        SecretKey key = new SecretKeySpec(jwtSecret.getBytes(), "HmacSHA256");
        return new NimbusJwtEncoder(new ImmutableSecret<>(key));
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        SecretKey key = new SecretKeySpec(jwtSecret.getBytes(), "HmacSHA256");
        return NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails regularUser = User.builder()
            .username("user")
            .password(passwordEncoder.encode("password123"))
            .roles("USER")
            .build();

        UserDetails adminUser = User.builder()
            .username("admin")
            .password(passwordEncoder.encode("admin123"))
            .roles("USER", "ADMIN")
            .build();

        return new InMemoryUserDetailsManager(regularUser, adminUser);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
        
        // 1. Change this to match the exact claim name in your JWT payload (e.g., "roles", "authorities", or "scope")
        grantedAuthoritiesConverter.setAuthoritiesClaimName("scope"); 
        
        // 2. Replace the default "SCOPE_" prefix with "ROLE_" so hasAnyRole() recognizes it
        grantedAuthoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(jwt -> {
            var authorities = grantedAuthoritiesConverter.convert(jwt);
            System.out.println("JWT Claims: " + jwt.getClaims());
            System.out.println("Extracted Authorities: " + authorities);
            return authorities;
        });
        
        return jwtAuthenticationConverter;
    }
}
