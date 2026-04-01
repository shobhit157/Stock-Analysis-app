package com.example.Stock_data.service;

import java.util.LinkedHashMap;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.example.Stock_data.dto.DatabricksResponseToken;
import com.fasterxml.jackson.core.JsonProcessingException;
//import com.example.movie_insight_backend.dto.DatabricksTokenResponse;
import com.fasterxml.jackson.databind.ObjectMapper;


//import tools.jackson.databind.ObjectMapper;


//import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class DatabricksAuthService {
	
	@Autowired
	private  RestTemplate restTemplate;
	@Autowired
	private  ObjectMapper objectMapper;
	
	 @Value("${databricks.host}")
	    private String databricksHost;

	    @Value("${databricks.client-id}")
	    private String clientId;

	    @Value("${databricks.client-secret}")
	    private String clientSecret;
	    
	    @Value("${databricks.dashboard-id}")
	    private String dashboardId;

	    
	    public DatabricksResponseToken getAccessToken() {
	        String tokenUrl = databricksHost + "/oidc/v1/token";

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

	        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
	        body.add("grant_type", "client_credentials");
	        body.add("client_id", clientId);
	        body.add("client_secret", clientSecret);
	        body.add("scope", "all-apis");

	        HttpEntity<MultiValueMap<String, String>> request =
	                new HttpEntity<>(body, headers);

	        return restTemplate.postForObject(
	                tokenUrl,
	                request,
	                DatabricksResponseToken.class
	        );
	    }

	    public Map<String, Object> getTokenDebugInfo() {
	        DatabricksResponseToken token = getAccessToken();

	        Map<String, Object> result = new LinkedHashMap<>();
	        result.put("tokenType", token.getTokenType());
	        result.put("expiresIn", token.getExpiresIn());
	        result.put("accessTokenPreview",
	                token.getAccessToken() != null && token.getAccessToken().length() > 20
	                        ? token.getAccessToken().substring(0, 20) + "..."
	                        : token.getAccessToken());

	        return result;
	    }
	    
	    public Map<String, Object> getViewerToken(String symbol) {

	    	String accessToken = getAccessToken().getAccessToken();

	        String url = UriComponentsBuilder.fromUriString(databricksHost + "/api/2.0/lakeview/dashboards/" + dashboardId + "/published/tokeninfo")
	                .queryParam("external_viewer_id", "user_" + symbol)
	                .queryParam("external_value", symbol)
	                .toUriString();

	        HttpHeaders headers = new HttpHeaders();
	        headers.setBearerAuth(accessToken);

	        HttpEntity<Void> request = new HttpEntity<>(headers);

	        ResponseEntity<Map> response = restTemplate.exchange(
	                url,
	                HttpMethod.GET,
	                request,
	                Map.class
	        );

	        return response.getBody();
	    }

		public String getScopedViewerToken(String symbol) {
			
			 Map<String, Object> tokenInfo = getViewerToken(symbol);
			
			 Object authorizationDetails = tokenInfo.remove("authorization_details");

		        String tokenUrl = databricksHost + "/oidc/v1/token";

		        HttpHeaders headers = new HttpHeaders();
		        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
		        body.add("grant_type", "client_credentials");
		        body.add("client_id", clientId);
		        body.add("client_secret", clientSecret);

		        for (Map.Entry<String, Object> entry : tokenInfo.entrySet()) {
		            body.add(entry.getKey(), String.valueOf(entry.getValue()));
		        }

		        try {
		            body.add("authorization_details", objectMapper.writeValueAsString(authorizationDetails));
		        } catch (JsonProcessingException e) {
		            throw new RuntimeException("Failed to serialize authorization_details", e);
		        }

		        HttpEntity<MultiValueMap<String, String>> request =
		                new HttpEntity<>(body, headers);

		        DatabricksResponseToken response =
		                restTemplate.postForObject(tokenUrl, request, DatabricksResponseToken.class);

		        if (response == null || response.getAccessToken() == null) {
		            throw new RuntimeException("Failed to get scoped viewer token from Databricks");
		        }

		        return response.getAccessToken();
			
		}
		
		

	
	

}
