package com.capgemini.reward_management_service.dto;

import  java.time.LocalDateTime;

public record ErrorResponseDto(String message, LocalDateTime timestamp) {
	
}
