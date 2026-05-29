package com.capgemini.reward_management_service.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "reward.rules")
public class RewardProperties {

    private int minimumAmount;

    private int firstThreshold;

    private int firstThresholdPoints;

    private int secondThresholdPoints;
}
