package com.capgemini.reward_management_service.dto;

import java.time.LocalDateTime;

public record ApiResponseDto<T>(boolean success, T data, LocalDateTime timestamp) {
	
}
