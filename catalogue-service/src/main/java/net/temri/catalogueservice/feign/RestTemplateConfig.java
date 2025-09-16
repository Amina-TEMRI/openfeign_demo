package net.temri.catalogueservice.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import net.temri.catalogueservice.config.AuthService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {



    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public AuthService oAuth2Service() {
        return new AuthService();
    }

    @Bean
    public RequestInterceptor requestInterceptor() {
        return (RequestTemplate template) -> {
            String access_token = oAuth2Service().getAccessToken();
            System.out.println("Access Token: " + access_token);
            template.header("Authorization", "Bearer " + access_token);
        };
    }
}
