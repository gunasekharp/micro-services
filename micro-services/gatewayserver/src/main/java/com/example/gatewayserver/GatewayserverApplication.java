package com.example.gatewayserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}

	@Bean
	public RouteLocator msBankRouteLocator(RouteLocatorBuilder routeLocatorBuilder){
		return routeLocatorBuilder.routes()
				.route(p->p
				.path("/msbank/accounts/**")
				.filters(f->f.rewritePath("/msbank/accounts/(?<segment>.*)","/${segment}"))
				.uri("lb://ACCOUNTS"))

				.route(p->p
				.path("/msbank/cards/**")
				.filters(f->f.rewritePath("/msbank/cards/(?<segment>.*)","/${segment}"))
				.uri("lb://CARDS"))

				.route(p->p
				.path("/msbank/loans/**")
				.filters(f->f.rewritePath("/msbank/loans/(?<segment>.*)","/${segment}"))
				.uri("lb://LOANS")).build();

	}

}
