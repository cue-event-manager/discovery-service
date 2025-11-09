package cue.edu.co.discoveryservice.eventbus.adapters.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "aws.sns")
public record SNSSenderProperties(
        String region,
        String topicArn
) {}
