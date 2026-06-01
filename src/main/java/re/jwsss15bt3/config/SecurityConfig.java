package re.jwsss15bt3.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // Trang chủ công khai
                        .requestMatchers("/")
                        .permitAll()

                        // Các endpoint còn lại yêu cầu đăng nhập
                        .anyRequest()
                        .authenticated()
                )

                // Hiển thị form login mặc định
                .formLogin(form -> form.permitAll())

                // Cho phép logout
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}
