package com.tcs.booking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;

@Configuration
public class FeignHeaderInterceptor {
	
    @Bean
    public RequestInterceptor requestInterceptor() {

        return requestTemplate -> {

            ServletRequestAttributes attributes =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

            if (attributes == null) {
                return;
            }

            HttpServletRequest request = attributes.getRequest();

            copyHeader(request, requestTemplate, "X-User-Id");
            copyHeader(request, requestTemplate, "X-User-Role");
            copyHeader(request, requestTemplate, "X-User-Email");
        };
    }

	private void copyHeader(HttpServletRequest request, RequestTemplate template, String headerName) {

		String value = request.getHeader(headerName);

		if (value != null && !value.isBlank()) {
			template.header(headerName, value);
		}
	}
}
