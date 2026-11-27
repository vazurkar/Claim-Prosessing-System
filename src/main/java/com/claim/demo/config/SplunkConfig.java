
package com.claim.demo.config;

import java.net.URL;

import jakarta.annotation.PostConstruct;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.appender.HttpAppender;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.Property;
import org.apache.logging.log4j.core.layout.JsonLayout;
import org.springframework.stereotype.Component;

@Component
public class SplunkConfig {

    @PostConstruct
    public void setupLogger() {

        try {
            LoggerContext ctx =
                    (LoggerContext) LogManager.getContext(false);

            Configuration config = ctx.getConfiguration();

            JsonLayout layout = JsonLayout.newBuilder()
                    .setConfiguration(config)
                    .setCompact(true)
                    .setEventEol(true)
                    .build();

            URL splunkUrl = new URL(
                    "https://SplunkServerDefaultCert:8088/services/collector/raw"
            );

            HttpAppender appender = HttpAppender.newBuilder()
                    .setName("SplunkHttpAppender")
                    .setUrl(splunkUrl)
                    .setLayout(layout)
                    .setConfiguration(config)
                    .setHeaders(new Property[]{
                            Property.createProperty(
                                    "Authorization",
                                    "Splunk claim-processing-hec-token"
                            )
                    })
                    .setConnectTimeoutMillis(3000)
                    .setReadTimeoutMillis(5000)
                    .build();

            appender.start();

            config.addAppender(appender);

            config.getRootLogger()
                    .addAppender(appender, null, null);

            ctx.updateLoggers();

            System.out.println("Splunk HTTP Appender configured successfully");

        } catch (Exception e) {
            System.err.println("Failed to configure Splunk appender");
            e.printStackTrace();
        }
    }
}
