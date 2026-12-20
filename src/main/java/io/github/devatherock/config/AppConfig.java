package io.github.devatherock.config;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.apache.kafka.common.security.oauthbearer.DefaultJwtRetriever;
import org.apache.kafka.common.security.oauthbearer.DefaultJwtValidator;

import io.micronaut.context.annotation.Factory;
import io.micronaut.core.annotation.ReflectionConfig;
import io.micronaut.core.annotation.ReflectionConfig.ReflectiveMethodConfig;
import io.micronaut.core.annotation.TypeHint.AccessType;
import jakarta.inject.Named;
import jakarta.inject.Singleton;
import net.logstash.logback.encoder.LogstashEncoder;

/**
 * Bean definitions for the application
 */
@Factory
@ReflectionConfig(type = LogstashEncoder.class, accessType = AccessType.ALL_PUBLIC_METHODS, methods = {
        @ReflectiveMethodConfig(name = "<init>")
})
@ReflectionConfig(type = DefaultJwtRetriever.class, accessType = AccessType.ALL_PUBLIC_METHODS)
@ReflectionConfig(type = DefaultJwtValidator.class, accessType = AccessType.ALL_PUBLIC_METHODS)
public class AppConfig {

    /**
     * Initializes a {@link ScheduledExecutorService} to run the lag collector job
     * in
     * 
     * @param applicationProperties
     * @return {@link ScheduledExecutorService}
     */
    @Named("lagMonitorScheduler")
    @Singleton
    public ScheduledExecutorService lagMonitorScheduler(ApplicationProperties applicationProperties) {
        return Executors.newScheduledThreadPool(applicationProperties.getLagMonitor().getThreadpoolSize());
    }
}
