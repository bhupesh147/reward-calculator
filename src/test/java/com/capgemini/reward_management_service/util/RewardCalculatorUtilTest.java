package com.capgemini.reward_management_service.util;

import com.capgemini.reward_management_service.config.RewardProperties;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RewardCalculatorUtilTest {

    private RewardProperties rewardProperties;

    @BeforeEach
    void setUp() {

        rewardProperties = new RewardProperties();

        rewardProperties.setMinimumAmount(50);

        rewardProperties.setFirstThreshold(100);

        rewardProperties.setFirstThresholdPoints(1);

        rewardProperties.setSecondThresholdPoints(2);
    }

    @Test
    void shouldReturn90PointsFor120Amount() {

        int points = RewardCalculatorUtil.calculatePoints(
                120,
                rewardProperties
        );

        Assertions.assertEquals(90, points);
    }

    @Test
    void shouldReturn50PointsFor100Amount() {

        int points = RewardCalculatorUtil.calculatePoints(
                100,
                rewardProperties
        );

        Assertions.assertEquals(50, points);
    }

    @Test
    void shouldReturn0ForLessThan50() {

        int points = RewardCalculatorUtil.calculatePoints(
                40,
                rewardProperties
        );

        Assertions.assertEquals(0, points);
    }

    @Test
    void shouldReturn25PointsFor75Amount() {

        int points = RewardCalculatorUtil.calculatePoints(
                75,
                rewardProperties
        );

        Assertions.assertEquals(25, points);
    }

    @Test
    void shouldReturn250PointsFor200Amount() {

        int points = RewardCalculatorUtil.calculatePoints(
                200,
                rewardProperties
        );

        Assertions.assertEquals(250, points);
    }
}