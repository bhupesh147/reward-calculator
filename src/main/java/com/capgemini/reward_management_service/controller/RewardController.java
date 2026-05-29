package com.capgemini.reward_management_service.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.capgemini.reward_management_service.dto.ApiResponseDto;
import com.capgemini.reward_management_service.dto.RewardResponseDto;
import com.capgemini.reward_management_service.service.RewardService;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/rewards")
@RequiredArgsConstructor
public class RewardController {

	@Autowired
    private RewardService rewardService;
	
	/**
	 * Fetch customer rewards based on transactions.
	 *
	 * Returns:
	 * - Transaction-wise reward points
	 * - Monthly aggregated rewards
	 * - Total reward points
	 *
	 * Optional startDate and endDate can be used
	 * to filter transactions by date range.
	 * @author Bhoopesh Maurya
	 */

    @GetMapping("/customers/{customerId}")
    public ResponseEntity<ApiResponseDto<RewardResponseDto>> getRewards(
            @PathVariable Long customerId,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate
    ) {

        RewardResponseDto response = rewardService.getCustomerRewards(
                customerId,
                startDate,
                endDate
        );

        return ResponseEntity.ok(
                new ApiResponseDto<>(
                        true,
                        response,
                        LocalDateTime.now()
                )
        );
    }
}