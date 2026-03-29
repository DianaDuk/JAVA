package org.example.ntudpfinder.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;

@Configuration
@Getter
public class JsoupConfig {

    @Value("${jsoup.timeout-ms:8000}")
    private int timeoutMs;

    @Value("${jsoup.cache-ttl-minutes:60}")
    private int cacheTtlMinutes;
}