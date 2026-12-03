package org.egworx.core_springboot.client;

import java.util.List;
import java.util.Map;
import org.springframework.core.ParameterizedTypeReference;
import org.egworx.core_springboot.dto.CoreDto;
import org.egworx.core_springboot.dto.request.CoreRequestDto;
import org.egworx.core_springboot.util.PrintJsonUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

public class ApiClient {
	public static void main(String[] args) {
		PrintJsonUtil printJsonUtil = new PrintJsonUtil();
		
		RestClient restClient = RestClient.builder()
                .baseUrl("http://localhost:8080")
                .build();

        Map<?, ?> authResponse = restClient.post()
                .uri("/core/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("username", "user", "password", "password123"))
                .retrieve()
                .body(Map.class);

        String jwtToken = (String) authResponse.get("token");
        
        // Test GET /core/v1/public/operation/query
        String queryResponse1 = restClient.get()
        		.uri(uriBuilder -> uriBuilder
        				.path("/core/v1/public/operation/query")
        				.queryParam("name", "Rich")
        				.queryParam("Id", 12)
        				.build())
        		.retrieve()
        		.body(String.class);
        
        System.out.println("GET /core/v1/public/operation/query?name=Rich&Id=12: " + queryResponse1);
        
        // Test GET /core/v1/public/operation/status/{status}
        String queryResponse2 = restClient.get()
        		.uri("/core/v1/public/operation/status/{status}", "myStatus")
        		.retrieve()
        		.body(String.class);
        
        System.out.println("GET /core/v1/public/operation/status/{status}: " + queryResponse2);

        List<CoreDto> getCoreListResponse = restClient.get()
                .uri("/core/v1/operation/get")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwtToken)
                .retrieve()
                .body(new ParameterizedTypeReference<List<CoreDto>>() {});

        System.out.println("GET (SECURE) /core/v1/operation/get: " + printJsonUtil.printJson(getCoreListResponse, "pretty"));
        
        CoreDto coreItemResponse = restClient.get()
                .uri("/core/v1/operation/{coreId}/get", 3)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwtToken)
                .retrieve()
                .body(CoreDto.class);

        System.out.println("GET (SECURE) /core/v1/operation/{coreId}/get: " + printJsonUtil.printJson(coreItemResponse, "pretty"));

        CoreDto updateResponse = restClient.put()
                .uri("/core/v1/operation/{coreId}/update", 5)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new CoreRequestDto(5L, "Nick Nicholson", "nnicholson@emaildomain.com", 777.77, true))
                .retrieve()
                .body(CoreDto.class);

        System.out.println("PUT (SECURE) /core/v1/operation/{coreId}/update: " + printJsonUtil.printJson(updateResponse, "pretty"));
	}
}