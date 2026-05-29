package com.capgemini.reward_management_service.service;

import java.time.LocalDate;

import com.capgemini.reward_management_service.dto.RewardResponseDto;

public interface RewardService {

    RewardResponseDto getCustomerRewards(
            Long customerId,
            LocalDate startDate,
            LocalDate endDate
    );
}
