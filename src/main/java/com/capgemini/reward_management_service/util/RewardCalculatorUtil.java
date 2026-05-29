package com.capgemini.reward_management_service.util;

import com.capgemini.reward_management_service.config.RewardProperties;


/**
 * Utility class for reward point calculation.
 *
 * Reward rules are configurable through
 * RewardProperties to support future changes
 * without modifying business logic.
  * @author Bhoopesh Maurya
 */

public class RewardCalculatorUtil {

    private RewardCalculatorUtil() {
    }

    
    /**
     * Calculates reward points based on
     * transaction amount and configured rules.
     */
    
    public static int calculatePoints(
            double amount,
            RewardProperties rewardProperties
    ) {

        int minimumAmount = rewardProperties.getMinimumAmount();

        int firstThreshold = rewardProperties.getFirstThreshold();

        int firstThresholdPoints =
                rewardProperties.getFirstThresholdPoints();

        int secondThresholdPoints =
                rewardProperties.getSecondThresholdPoints();

        int points = 0;

        if (amount > firstThreshold) {

            points +=
                    (firstThreshold - minimumAmount)
                            * firstThresholdPoints;

            points +=
                    (amount - firstThreshold)
                            * secondThresholdPoints;

        } else if (amount > minimumAmount) {

            points +=
                    (amount - minimumAmount)
                            * firstThresholdPoints;
        }

        return points;
    }
}