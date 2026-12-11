package com.oneshort.presentation.perbashket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class KonfigurimiWeb implements WebMvcConfigurer {

    private final KycjaInterceptor kycjaInterceptor;

    public KonfigurimiWeb(KycjaInterceptor kycjaInterceptor) {
        this.kycjaInterceptor = kycjaInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(kycjaInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/perdoruesit/kycu", "/api/perdoruesit/regjistrohu");
    }
}
