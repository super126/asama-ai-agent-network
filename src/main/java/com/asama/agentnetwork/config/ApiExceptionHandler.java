package com.asama.agentnetwork.config;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
	 @ExceptionHandler(IllegalArgumentException.class)
	    public ResponseEntity<Map<String, String>> handleBadRequest(
	            IllegalArgumentException ex) {

	        Map<String, String> error = new LinkedHashMap<>();
	        error.put("error", ex.getMessage());

	        return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body(error);
	    }

	    @ExceptionHandler(IllegalStateException.class)
	    public ResponseEntity<Map<String, String>> handleConflict(
	            IllegalStateException ex) {

	        Map<String, String> error = new LinkedHashMap<>();
	        error.put("error", ex.getMessage());

	        return ResponseEntity
	                .status(HttpStatus.CONFLICT)
	                .body(error);
	    }
}
