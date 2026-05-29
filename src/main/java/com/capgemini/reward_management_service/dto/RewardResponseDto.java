package com.capgemini.reward_management_service.dto;

import java.util.List;

public record RewardResponseDto(Long customerId, String customerName, List<TransactionRewardDto> transactions, List<MonthlyRewardDto> monthlyRewards, int totalPoints) {
	
}
