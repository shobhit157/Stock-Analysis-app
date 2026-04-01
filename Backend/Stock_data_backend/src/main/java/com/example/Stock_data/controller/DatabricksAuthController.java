package com.example.Stock_data.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Stock_data.service.DatabricksAuthService;
//import com.example.movie_insight_backend.entity.User;

@RestController
@RequestMapping("/api/databricks")
public class DatabricksAuthController {
	
	@Autowired
	private DatabricksAuthService databricksAuthService;

	@GetMapping("/token-test")
    public ResponseEntity<Map<String, Object>> testToken() {
        return ResponseEntity.ok(databricksAuthService.getTokenDebugInfo());
    }
	
	@GetMapping("/viewer-token")
	public ResponseEntity<?> getViewerToken(@RequestParam String symbol) {
		

	    String scopedToken = databricksAuthService.getScopedViewerToken(symbol);

	    Map<String, String> result = new LinkedHashMap<>();
	    result.put("token", scopedToken);

	    return ResponseEntity.ok(result);
	}
}
