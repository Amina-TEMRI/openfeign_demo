package net.temri.catalogueservice.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor requestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                // ⚠️ Ici tu mets ton token d’accès Keycloak (pour tester en dur)
                String accessToken = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICI4cmNUakQyalpzRC1nV2RhWWJMdWdBWHprbDZORHROU2hkY1BjZGxyNUU4In0.eyJleHAiOjE3NTc2MTI3MzYsImlhdCI6MTc1NzYxMjQzNiwianRpIjoib25ydHJvOjdlNDhiOTc2LTMxNDgtNGYwMi02NzAwLTk1ZGZhZjY2ODk0YSIsImlzcyI6Imh0dHA6Ly9sb2NhbGhvc3Q6ODA4MC9yZWFsbXMvb3BlbmZlaWduLXJlYWxtIiwiYXVkIjoiYWNjb3VudCIsInN1YiI6ImE1NzY4NWIyLTlmMWMtNGM4Ny05NWJjLTc5NTgyMThjZDg2ZSIsInR5cCI6IkJlYXJlciIsImF6cCI6ImNhdGFsb2d1ZS1jbGllbnQiLCJzaWQiOiJlNzViYTJmMy1lMTlhLTQzNGItOWUyYi0zYmY3YWVjYmJiYzYiLCJhY3IiOiIxIiwiYWxsb3dlZC1vcmlnaW5zIjpbIi8qIl0sInJlYWxtX2FjY2VzcyI6eyJyb2xlcyI6WyJVc2VyIiwib2ZmbGluZV9hY2Nlc3MiLCJkZWZhdWx0LXJvbGVzLW9wZW5mZWlnbi1yZWFsbSIsInVtYV9hdXRob3JpemF0aW9uIl19LCJyZXNvdXJjZV9hY2Nlc3MiOnsiYWNjb3VudCI6eyJyb2xlcyI6WyJtYW5hZ2UtYWNjb3VudCIsIm1hbmFnZS1hY2NvdW50LWxpbmtzIiwidmlldy1wcm9maWxlIl19fSwic2NvcGUiOiJwcm9maWxlIGVtYWlsIiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJuYW1lIjoiQU1JTkEgVEVNUkkiLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJ1c2VyMSIsImdpdmVuX25hbWUiOiJBTUlOQSIsImZhbWlseV9uYW1lIjoiVEVNUkkiLCJlbWFpbCI6ImFtaW5hQGdtYWlsLmNvbSJ9.QwZiY23qgqQhTf6rvif9iTufFKxmsWe2knjFkuD3bsjZbH1z8Px7CRh0h2fOxxvJsPtYC7-qHy8u83Yxtocro0Y0_MPEvHI2fFgtLsXd_0YjTcMAh4GwEz_0_TYr0lbxZygN-dnjq7qpQXbh-myJrUtef2c1rOS51bkhdYdBmT2e2i53ZV8yBjzn1Lp7hIj4e7F7lUclnPd-Kyi8mkBzyW0iTbtIdwPCw5jOxMDE0jrJG_T0z2_yuaPOlDdk7G1s8CODzhdj5-yu9aSL8Q0y8jWdJD338FGwb2ncCNI23-YzDXMEZCDrwoSNGVbPa1CO022MIYEDbgT9Vtl-Ia9IFA";
                template.header("Authorization", "Bearer " + accessToken);
            }
        };
    }
}
