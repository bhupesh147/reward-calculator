package com.capgemini.reward_management_service.dto;

import java.time.LocalDate;

public record TransactionRewardDto(
        Double amount,
        LocalDate transactionDate,
        int rewardPoints
) {
}
