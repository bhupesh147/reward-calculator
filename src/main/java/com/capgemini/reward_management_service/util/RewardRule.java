package com.capgemini.reward_management_service.util;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RewardRule {

    private int lowerLimit;
    private int upperLimit;
    private int multiplier;
}
