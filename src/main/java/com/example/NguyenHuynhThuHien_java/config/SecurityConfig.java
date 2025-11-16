package com.example.NguyenHuynhThuHien_java.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.NguyenHuynhThuHien_java.security.JwtAuthenticationFilter;
import com.example.NguyenHuynhThuHien_java.service.impl.CustomUserDetailsService;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
            AuthenticationProvider authenticationProvider) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {}) 
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))// Không sử dụng session
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()//cho phép tất cả các API auth
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()//cho phép tất cả preflight request
                .requestMatchers("/images/**").permitAll()//cho phép truy cập hình ảnh
                 .requestMatchers("/api/auth/me").authenticated()// cần token hợp lệ
                // .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/categories/**")
                //     .hasAnyRole("USER", "ADMIN")

                // .requestMatchers(HttpMethod.POST, "/api/products/**", "/api/categories/**")
                //     .hasRole("ADMIN")

                // .requestMatchers(HttpMethod.PUT, "/api/products/**", "/api/categories/**")
                //     .hasRole("ADMIN")

                // .requestMatchers(HttpMethod.DELETE, "/api/products/**", "/api/categories/**")
                //     .hasRole("ADMIN")


                // ✅ GET products + categories: USER hoặc ADMIN đều xem được
                .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/categories/**")
                .hasAnyRole("USER", "ADMIN")
                // ✅ POST + PUT + DELETE chỉ ADMIN
                .requestMatchers(HttpMethod.POST, "/api/products/**", "/api/categories/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/products/**", "/api/categories/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/products/**", "/api/categories/**")
                .hasRole("ADMIN")
                .requestMatchers("/api/cart/all").hasRole("ADMIN")

                .requestMatchers("/api/users/**").hasRole("ADMIN")


                
                
                .anyRequest().authenticated()
                )
                .authenticationProvider(authenticationProvider) // THÊM 
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    //     http
    //             .csrf(csrf -> csrf.disable())
    //             .authorizeHttpRequests(auth -> auth
    //                     // open auth endpoints
    //                     .requestMatchers("/api/auth/**").permitAll()
    //         // Allow CORS preflight requests
    //         .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
    //                     // Allow authenticated users (USER or ADMIN) to perform GET on products and categories
    //                     .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/categories/**").hasAnyRole("USER", "ADMIN")
    //                     // Restrict write operations on products/categories and all users endpoints to ADMIN
    //                     .requestMatchers("/api/products/**", "/api/categories/**", "/api/users/**").hasRole("ADMIN")
    //                     .anyRequest().authenticated()
    //             )
    //             .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    //     return http.build();
    // }
    @Bean
    public AuthenticationProvider authenticationProvider(CustomUserDetailsService userDetailsService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(CustomUserDetailsService customUserDetailsService) {
        return customUserDetailsService;
    }

}

// package com.example.NguyenHuynhThuHien_java.config;
// import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
// import com.example.NguyenHuynhThuHien_java.service.impl.UserDetailsServiceImpl;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.ProviderManager;
// import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
// import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.config.http.SessionCreationPolicy;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.web.SecurityFilterChain;
// import com.example.NguyenHuynhThuHien_java.security.JwtAuthenticationFilter;
// import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
// @Configuration
// @EnableWebSecurity
// @EnableMethodSecurity(prePostEnabled = true)
// public class SecurityConfig {
//     private final JwtAuthenticationFilter jwtAuthFilter;
//     public SecurityConfig(JwtAuthenticationFilter jwtAuthFilter) {
//         this.jwtAuthFilter = jwtAuthFilter;
//     }
//     // @Bean
//     // public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
//     //     UserDetails user = User.builder()
//     //             .username("admin")
//     //             .password(passwordEncoder.encode("123456"))
//     //             .roles("ADMIN")
//     //             .build();
//     //     return new InMemoryUserDetailsManager(user);
//     // }
//     // public UserDetailsService userDetailsService(UserRepository userRepository) {
//     //     return new UserDetailsServiceImpl(userRepository);
//     // }
//     @Bean
//     public PasswordEncoder passwordEncoder() {
//         return new BCryptPasswordEncoder();
//     }
//     @Bean
//     // public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
//     //     DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//     //     authProvider.setUserDetailsService(userDetailsService);
//     //     authProvider.setPasswordEncoder(passwordEncoder);
//     //     return authProvider;
//     // }
//     public DaoAuthenticationProvider authenticationProvider(UserDetailsServiceImpl userDetailsService, PasswordEncoder passwordEncoder) {
//         DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//         authProvider.setUserDetailsService(userDetailsService);
//         authProvider.setPasswordEncoder(passwordEncoder);
//         return authProvider;
//     }
//     @Bean
//     public AuthenticationManager authenticationManager(DaoAuthenticationProvider authenticationProvider) {
//         return new ProviderManager(authenticationProvider);
//     }
//     @Bean
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//         http
//                 .csrf(csrf -> csrf.disable())//Tắt CSRF
//                 .sessionManagement(session -> session
//                 .sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Không sử dụng session
//                 .authorizeHttpRequests(auth -> auth
//                 .requestMatchers("/api/auth/register").permitAll()//cho phép đky
//                 .requestMatchers("/error", "/favicon.ico").permitAll()//cho phép truy cập trang lỗi và favicon
//                 .requestMatchers("/api/auth/login").permitAll()//cho phép login
//                  .requestMatchers("/error").permitAll()//cho phép truy cập trang lỗiyyy
//                 .requestMatchers("/api/auth/users").hasRole("ADMIN")//chỉ ADMIN mới lấy ds user
//                 .requestMatchers("/api/products/**","/api/categories/**").authenticated()//cả admin và User
//                 .anyRequest().authenticated()//các API khác cần xác thực đăng nhập
//                 ).addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
//                 .formLogin(login -> login.disable()) // Tắt form login mặc định của Spring Security
//                 .httpBasic(httpBasic -> httpBasic.disable()); // Tắt xác thực HTTP Basic
//         return http.build();
//     }
        
    // }
