package com.capgemini.reward_management_service.service.impl;

import com.capgemini.reward_management_service.config.RewardProperties;
import com.capgemini.reward_management_service.dto.MonthlyRewardDto;
import com.capgemini.reward_management_service.dto.RewardResponseDto;
import com.capgemini.reward_management_service.dto.TransactionRewardDto;
import com.capgemini.reward_management_service.entity.Transaction;
import com.capgemini.reward_management_service.exception.ResourceNotFoundException;
import com.capgemini.reward_management_service.repository.TransactionRepository;
import com.capgemini.reward_management_service.service.RewardService;
import com.capgemini.reward_management_service.util.RewardCalculatorUtil;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;

import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

@Service
@Slf4j
public class RewardServiceImpl implements RewardService {

    private final TransactionRepository transactionRepository;

    private final RewardProperties rewardProperties;

    public RewardServiceImpl(
            TransactionRepository transactionRepository,
            RewardProperties rewardProperties
    ) {
        this.transactionRepository = transactionRepository;
        this.rewardProperties = rewardProperties;
    }

    
    /**
     * Fetches customer transactions and calculates:
     * - Transaction-wise reward points
     * - Monthly reward points
     * - Total reward points
     *
     * Supports optional date range filtering using
     * startDate and endDate.
     *
     * Throws ResourceNotFoundException if no
     * transactions are found for the customer.
     * @author Bhoopesh Maurya
     */
    
    @Override
    public RewardResponseDto getCustomerRewards(
            Long customerId,
            LocalDate startDate,
            LocalDate endDate
    ) {

        log.info(
                "Fetching rewards for customerId: {}",
                customerId
        );

        List<Transaction> transactions;

        if (startDate != null && endDate != null) {

            transactions =
                    transactionRepository
                            .findByCustomerIdAndTransactionDateBetween(
                                    customerId,
                                    startDate,
                                    endDate
                            );

        } else {

            transactions =
                    transactionRepository
                            .findByCustomerId(customerId);
        }

        if (transactions.isEmpty()) {

            throw new ResourceNotFoundException(
                    "No transactions found for customer id: "
                            + customerId
            );
        }

        List<TransactionRewardDto> transactionRewards =
                transactions.stream()
                        .map(txn -> new TransactionRewardDto(
                                txn.getAmount(),
                                txn.getTransactionDate(),
                                RewardCalculatorUtil.calculatePoints(
                                        txn.getAmount(),
                                        rewardProperties
                                )
                        ))
                        .toList();

        Map<Month, Integer> monthlyRewards =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                txn -> txn.getTransactionDate().getMonth(),
                                Collectors.summingInt(
                                        txn -> RewardCalculatorUtil
                                                .calculatePoints(
                                                        txn.getAmount(),
                                                        rewardProperties
                                                )
                                )
                        ));

        List<MonthlyRewardDto> monthlyRewardDtos =
                monthlyRewards.entrySet()
                        .stream()
                        .sorted(Map.Entry.comparingByKey())
                        .map(entry -> new MonthlyRewardDto(
                                entry.getKey().name(),
                                entry.getValue()
                        ))
                        .toList();

        int totalRewards =
                monthlyRewardDtos.stream()
                        .mapToInt(MonthlyRewardDto::points)
                        .sum();

        Transaction firstTransaction = transactions.get(0);

        return new RewardResponseDto(
                customerId,
                firstTransaction.getCustomerName(),
                transactionRewards,
                monthlyRewardDtos,
                totalRewards
        );
    }
}