package com.capgemini.reward_management_service.service.impl;

import com.capgemini.reward_management_service.config.RewardProperties;
import com.capgemini.reward_management_service.dto.RewardResponseDto;
import com.capgemini.reward_management_service.entity.Transaction;
import com.capgemini.reward_management_service.repository.TransactionRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RewardServiceImplTest {

    @Mock
    private TransactionRepository transactionRepository;

    private RewardServiceImpl rewardService;

    private List<Transaction> transactions;

    @BeforeEach
    void setup() {

        RewardProperties rewardProperties =
                new RewardProperties();

        rewardProperties.setMinimumAmount(50);

        rewardProperties.setFirstThreshold(100);

        rewardProperties.setFirstThresholdPoints(1);

        rewardProperties.setSecondThresholdPoints(2);

        rewardService = new RewardServiceImpl(
                transactionRepository,
                rewardProperties
        );

        Transaction transaction = new Transaction();

        transaction.setId(1L);

        transaction.setCustomerId(101L);

        transaction.setCustomerName("John Doe");

        transaction.setAmount(120.0);

        transaction.setTransactionDate(LocalDate.now());

        transactions = List.of(transaction);
    }

    @Test
    void shouldReturnRewardResponse() {

        when(transactionRepository.findByCustomerId(101L))
                .thenReturn(transactions);

        RewardResponseDto response =
                rewardService.getCustomerRewards(
                        101L,
                        null,
                        null
                );

        assertEquals(90, response.totalPoints());

        assertEquals(
                "John Doe",
                response.customerName()
        );
    }
}